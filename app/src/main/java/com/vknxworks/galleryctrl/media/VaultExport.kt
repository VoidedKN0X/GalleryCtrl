package com.vknxworks.galleryctrl.media

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.Closeable
import java.io.EOFException
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.security.GeneralSecurityException
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

/** Not a GalleryCtrl vault export, or a newer kind this version can't read. */
class NotAnExportException : IOException("not a vault export")

/** The password doesn't open the export. */
class WrongExportPasswordException : IOException("wrong password")

/**
 * Reads a password-protected copy of a vault (`.gcvault`), as GalleryCtrl for Linux writes it:
 *
 * ```
 * header:  "GCVX" | version (1 byte) = 1 | key derivation (1) = 1 | rounds (4, big endian) | salt (16)
 * entry:   'E' | length (4) | sealed details | length (4, 0 = none) | sealed thumbnail | length (8) | the file in [VaultFormat]
 * end:     'Z' | length (4) | sealed {"count":n}
 * ```
 *
 * The export key is PBKDF2-HMAC-SHA256(password, salt, rounds), 32 bytes. "Sealed" is a 12-byte nonce, AES-256-GCM and
 * its tag. Every photo or video is a vault file whose own key is wrapped by the export key instead of the phone's.
 *
 * The file is read once from start to end, so it can come from any app that offers files. It is never changed.
 */
class VaultExportReader private constructor(private val input: InputStream, private val key: ByteArray) : Closeable {
    @Serializable
    data class Details(val name: String, val mime: String, val date: Long, val size: Long, val width: Int = 0, val height: Int = 0)

    @Serializable
    private data class End(val count: Long)

    sealed class Next {
        /** One photo or video. Its encrypted file, [length] bytes, comes next: [copyFile] or [skipFile]. */
        class Entry(val details: Details, val thumbnail: ByteArray, val length: Long) : Next()

        /** The end, with the number of entries the export was written with. */
        class End(val count: Long) : Next()

        /** The file stops here without its end. */
        data object CutOff : Next()
    }

    /** Opens the files inside with the export key. */
    val wrapper: KeyWrapper = object : KeyWrapper {
        override fun wrap(key: ByteArray): ByteArray = throw UnsupportedOperationException("exports are only read")

        override fun unwrap(wrapped: ByteArray): ByteArray {
            if (wrapped.size <= 1 + NONCE || wrapped[0].toInt() != NONCE) throw VaultFormatException("bad wrapped key")
            return open(wrapped.copyOfRange(1, wrapped.size)) ?: throw VaultFormatException("the key can't be unwrapped")
        }
    }

    private var first = true

    private fun open(sealed: ByteArray): ByteArray? {
        if (sealed.size < NONCE + VaultFormat.TAG_BYTES) return null
        return try {
            val c = Cipher.getInstance("AES/GCM/NoPadding")
            c.init(Cipher.DECRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(128, sealed, 0, NONCE))
            c.doFinal(sealed, NONCE, sealed.size - NONCE)
        } catch (e: GeneralSecurityException) {
            null
        }
    }

    private fun exactly(n: Int): ByteArray = input.readNBytes(n).also { if (it.size != n) throw EOFException() }

    private fun number(bytes: Int): Long = exactly(bytes).fold(0L) { a, b -> (a shl 8) or (b.toLong() and 0xFF) }

    /** A sealed piece; empty when there is none. */
    private fun small(isFirst: Boolean): ByteArray {
        val n = number(4)
        if (n == 0L) return ByteArray(0)
        if (n !in 1..MAX_SMALL) throw VaultFormatException("too large")
        return open(exactly(n.toInt())) ?: throw if (isFirst) WrongExportPasswordException() else VaultFormatException("damaged")
    }

    /**
     * The next record. Throws [WrongExportPasswordException] when the password doesn't open the first one, and
     * [VaultFormatException] when the file is damaged here.
     */
    fun next(): Next {
        val isFirst = first
        first = false
        try {
            return when (input.read()) {
                -1 -> Next.CutOff
                'Z'.code -> Next.End(parse<End>(small(isFirst)).count)
                'E'.code -> {
                    // Only a name, never a place: the name is used again when a photo leaves the vault.
                    val details = parse<Details>(small(isFirst)).let { it.copy(name = it.name.substringAfterLast('/')) }
                    val thumbnail = small(isFirst = false)
                    val length = number(8)
                    if (length <= 0) throw VaultFormatException("damaged")
                    Next.Entry(details, thumbnail, length)
                }
                else -> throw VaultFormatException("damaged")
            }
        } catch (e: EOFException) {
            return Next.CutOff
        }
    }

    private inline fun <reified T> parse(bytes: ByteArray): T = try {
        json.decodeFromString<T>(bytes.decodeToString())
    } catch (e: IllegalArgumentException) {
        throw VaultFormatException("damaged", e)
    }

    /** Copies the entry's file to [to], still encrypted. False when the export stops before its end. */
    fun copyFile(entry: Next.Entry, to: File): Boolean = to.outputStream().use { out -> pass(entry.length) { b, n -> out.write(b, 0, n) } }

    fun skipFile(entry: Next.Entry): Boolean = pass(entry.length) { _, _ -> }

    private fun pass(length: Long, use: (ByteArray, Int) -> Unit): Boolean {
        val buf = ByteArray(64 * 1024)
        var left = length
        while (left > 0) {
            val n = input.read(buf, 0, minOf(left, buf.size.toLong()).toInt())
            if (n < 0) return false
            use(buf, n)
            left -= n
        }
        return true
    }

    override fun close() {
        key.fill(0)
        input.close()
    }

    companion object {
        private val MAGIC = "GCVX".encodeToByteArray()
        private const val NONCE = 12
        private const val MAX_SMALL = 8L * 1024 * 1024
        private const val MAX_ROUNDS = 20_000_000
        const val LEAST_ROUNDS = 100_000
        private val json = Json { ignoreUnknownKeys = true }

        /** Reads the header and works out the key (slow on purpose: a second or so). [input] is closed when this fails. */
        fun open(input: InputStream, password: CharArray, leastRounds: Int = LEAST_ROUNDS): VaultExportReader {
            try {
                val h = input.readNBytes(26)
                if (h.size != 26 || !h.copyOf(4).contentEquals(MAGIC) || h[4].toInt() != 1 || h[5].toInt() != 1) throw NotAnExportException()
                val rounds = h.copyOfRange(6, 10).fold(0L) { a, b -> (a shl 8) or (b.toLong() and 0xFF) }
                if (rounds !in leastRounds..MAX_ROUNDS) throw NotAnExportException()
                val spec = PBEKeySpec(password, h.copyOfRange(10, 26), rounds.toInt(), 256)
                val key = try {
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
                } finally {
                    spec.clearPassword()
                }
                return VaultExportReader(input, key)
            } catch (t: Throwable) {
                input.close()
                throw t
            }
        }
    }
}

/** What came out of an export. */
data class ImportResult(
    val added: Int = 0,
    /** Already in the vault (same name, size and date): left alone. */
    val already: Int = 0,
    /** Damaged, and left out. */
    val damaged: Int = 0,
    /** False when the file stopped before its end. */
    val complete: Boolean = true,
)

/**
 * Goes through an export and hands every whole photo or video that isn't [known] yet to [store], as a reader of its
 * plaintext in which every piece is checked. [scratch] holds one entry at a time, still encrypted, and is removed.
 * [store] returns false to stop (the vault was erased meanwhile).
 */
inline fun importExport(
    export: VaultExportReader,
    scratch: File,
    known: (VaultExportReader.Details) -> Boolean,
    store: (VaultExportReader.Details, ByteArray, ChunkedReader) -> Boolean,
): ImportResult {
    var r = ImportResult()
    var seen = 0L
    try {
        while (true) {
            val next = try {
                export.next()
            } catch (e: VaultFormatException) {
                // Where the next entry starts isn't certain any more.
                return r.copy(damaged = r.damaged + 1, complete = false)
            }
            when (next) {
                VaultExportReader.Next.CutOff -> return r.copy(complete = false)
                is VaultExportReader.Next.End -> return r.copy(complete = next.count == seen)
                is VaultExportReader.Next.Entry -> {
                    seen++
                    val d = next.details
                    val sound = d.name.isNotBlank() && d.size >= 0 && (d.mime.startsWith("image/") || d.mime.startsWith("video/"))
                    if (!sound || known(d)) {
                        if (!export.skipFile(next)) return r.copy(complete = false)
                        r = if (sound) r.copy(already = r.already + 1) else r.copy(damaged = r.damaged + 1)
                        continue
                    }
                    if (!export.copyFile(next, scratch)) return r.copy(complete = false)
                    try {
                        val go = ChunkedReader.open(scratch, export.wrapper).use { file ->
                            if (file.size != d.size) throw VaultFormatException("size differs")
                            store(d, next.thumbnail, file)
                        }
                        if (!go) return r.copy(complete = false)
                        r = r.copy(added = r.added + 1)
                    } catch (e: VaultFormatException) {
                        r = r.copy(damaged = r.damaged + 1)
                    }
                }
            }
        }
    } finally {
        scratch.delete()
    }
}
