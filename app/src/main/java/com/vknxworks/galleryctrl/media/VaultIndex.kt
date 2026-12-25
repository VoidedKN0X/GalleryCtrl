package com.vknxworks.galleryctrl.media

import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.security.SecureRandom
import java.util.UUID
import javax.crypto.AEADBadTagException

/** The vault's own key, in the phone's secure storage. */
interface VaultKey {
    /** Throws when the key can't be used. Makes a new key when there is none only if [mayMake]. */
    fun encrypt(plain: ByteArray, mayMake: Boolean): ByteArray

    /** Throws [AEADBadTagException] when this was made with another key (or changed), anything else when the key can't be used. */
    fun decrypt(sealed: ByteArray): ByteArray

    /** False when the secure storage says there is no such key. Throws when it doesn't answer. */
    fun exists(): Boolean
}

/**
 * The vault's key. Making one takes the place of the old one for good, so never because it only wasn't found or didn't
 * answer just now: only with [mayMake] (there is nothing in the vault that the old one could open) and when there is
 * none, or [tryOut] says it can't be used and that isn't because the phone's secure storage is [busy].
 */
internal fun <K> usableKey(mayMake: Boolean, find: () -> K?, tryOut: (K) -> Unit, busy: (Throwable) -> Boolean, make: () -> K): K {
    val old = try {
        find()?.also { if (mayMake) tryOut(it) }
    } catch (e: Exception) {
        if (!mayMake || busy(e)) throw e
        null
    }
    return old ?: if (mayMake) make() else throw IOException("no vault key")
}

enum class VaultState {
    Loading,

    /** The list is complete and can be changed. */
    Ready,

    /** The list can't be opened right now. Nothing is written until it opens. */
    NotNow,

    /** Checked: the key is gone, was replaced, or can't be used, also after a restart of the phone. */
    Lost,
}

/**
 * The encrypted list of what is in the vault (`index.bin`), and the only place that decides what it means when that
 * list can't be opened. Without anything of Android, so it can be tested on its own.
 *
 * - One failure never counts: an index that doesn't open stays where it is, under its own name, and nothing is written.
 * - Versions before this one put such an index aside (`index.unreadable-<time>.bin`) and went on with an empty list.
 *   Those are looked for again and added to the list, by id.
 * - A photo or video without a place in the list is never deleted. When no list knows it (one is damaged or missing, or
 *   adding it was cut off) while the key works, it is listed again from the file itself, or counted if it doesn't open.
 *
 * Not safe to call from two threads at once: [Vault] guards it.
 */
class VaultIndex(
    private val dir: File,
    private val key: VaultKey,
    private val files: KeyWrapper,
    private val bootCount: () -> Int,
    private val pause: (Long) -> Unit = Thread::sleep,
) {
    private val index = File(dir, "index.bin")
    private val legacyIndex = File(dir, "index.json")

    /** The phone's count of restarts when the key first failed; gone once it works. */
    private val failing = File(dir, "key.failing")
    private val json = Json { ignoreUnknownKeys = true }

    /** [closed]: photos and videos that are stored but can't be shown. */
    class Loaded(val state: VaultState, val entries: List<VaultEntry>, val closed: Int = 0)

    var state = VaultState.Loading
        private set

    fun load(): Loaded = read().also { state = it.state }

    private fun read(): Loaded {
        val aside = setAside()
        val main = index.takeIf { it.exists() } ?: legacyIndex.takeIf { it.exists() }
        val stored = stored()
        if (main == null && aside.isEmpty()) {
            if (stored.isEmpty()) return Loaded(VaultState.Ready, emptyList())
            // Photos and no list at all: not an empty vault.
            return when (keyState()) {
                KeyState.Gone -> Loaded(VaultState.Lost, emptyList(), stored.size)
                KeyState.NotNow -> Loaded(VaultState.NotNow, emptyList(), stored.size)
                KeyState.Works -> {
                    val list = found(stored)
                    if (list.isNotEmpty()) runCatching { write(list) {} }
                    Loaded(VaultState.Ready, list, stored.size - list.size)
                }
            }
        }

        val opened = HashMap<File, List<VaultEntry>>()
        val all = aside + listOfNotNull(main)
        val damaged = HashSet<File>()
        fun openRest() = all.filterNot { it in opened }.forEach { f ->
            try {
                opened[f] = open(f)
                damaged -= f
            } catch (e: Exception) {
                // Only these two say something about the file itself; anything else can pass.
                if (e is AEADBadTagException || e is SerializationException) damaged += f else damaged -= f
            }
        }
        openRest()
        if (opened.keys.any { it != legacyIndex }) failing.delete()
        var certain = false
        if (opened.size < all.size && nothingStored()) {
            // The vault was used and emptied again: such a list names nothing that is still there, and its key may be lost.
            // It stays until the next photo is added, and doesn't stand in the way of that.
            if (legacyIndex in opened) legacyIndex.wipe()
            return Loaded(VaultState.Ready, emptyList())
        }
        if (opened.size < all.size) {
            when (keyState()) {
                KeyState.Works -> {
                    // The key was only away for a moment, or these really are damaged or from another key.
                    openRest()
                    certain = damaged.size == all.size - opened.size
                }
                KeyState.NotNow -> Unit
                KeyState.Gone -> if (main !in opened) return Loaded(VaultState.Lost, emptyList(), stored.size)
            }
            if (main != null && main !in opened && !certain) return Loaded(VaultState.NotNow, emptyList(), stored.size)
            if (main == null && opened.isEmpty() && !certain) return Loaded(VaultState.NotNow, emptyList(), stored.size)
        }

        val current = main?.let { opened[it] }.orEmpty()
        // Newer lists win. Something deleted or restored since has no file any more and doesn't come back.
        val byId = LinkedHashMap<String, VaultEntry>()
        aside.asReversed().forEach { f -> opened[f].orEmpty().forEach { if (it.id in stored) byId.putIfAbsent(it.id, it) } }
        current.forEach { byId.remove(it.id) }
        var list = byId.values + current
        // Photos in no list: from a list that is damaged, or from an add that was cut off before it was listed. Not while a
        // list may still open later: that one knows their names.
        if (certain || opened.size == all.size) list = found(stored - list.mapTo(HashSet()) { it.id }) + list
        val closed = (stored - list.mapTo(HashSet()) { it.id }).size

        // The key works but opens neither the list nor any photo: they were made with another key.
        if (opened.size < all.size && main !in opened && list.isEmpty() && closed > 0) return Loaded(VaultState.Lost, emptyList(), closed)

        val unread = main != null && main !in opened
        if (list != current || main == legacyIndex || unread) {
            val saved = runCatching {
                if (main == index && unread) moveAside(index)
                write(list) {}
            }.isSuccess
            if (saved) {
                aside.filter { it in opened }.forEach { it.delete() }
                if (legacyIndex in opened) legacyIndex.wipe()
            } else if (unread) {
                return Loaded(VaultState.NotNow, emptyList(), stored.size)
            }
        } else {
            // Everything in them is in the list already.
            aside.filter { it in opened }.forEach { it.delete() }
        }
        return Loaded(VaultState.Ready, list, closed)
    }

    /** Replaces the list, all or nothing. [between] runs once the new list is safely written and before it counts. */
    fun save(list: List<VaultEntry>, between: () -> Unit = {}) {
        if (state != VaultState.Ready) throw IOException("the vault isn't open")
        write(list, between)
    }

    /**
     * [save] after new files were made for [added]. When the list can't be written, they go again, or they would turn up
     * later as copies under made-up names. Only these, and only when [original] read the photo or video again where it came
     * from and found the same content; the others stay and are listed again from the file.
     */
    fun saveAdded(list: List<VaultEntry>, added: List<String>, original: (id: String) -> Boolean) {
        try {
            save(list)
        } catch (e: Exception) {
            for (id in added) if (runCatching { original(id) }.getOrDefault(false)) {
                VaultConversion.chunkedFile(dir, id).delete()
                File(dir, "$id.thumb").delete()
            }
            throw e
        }
    }

    private fun write(list: List<VaultEntry>, between: () -> Unit) {
        val plain = json.encodeToString(list).encodeToByteArray()
        val sealed = patiently { key.encrypt(plain, mayMakeKey()) }
        if (!patiently { key.decrypt(sealed) }.contentEquals(plain)) throw IOException("read back something else")
        val tmp = File(dir, "index.bin.tmp")
        try {
            FileOutputStream(tmp).use { it.write(sealed); it.fd.sync() }
            between()
            if (!tmp.renameTo(index)) throw IOException("rename failed")
        } finally {
            tmp.delete()
        }
    }

    /**
     * A new key would shut out everything that was made with the old one: only for a vault with nothing in it. A list
     * alone is nothing: it only says what is in the files.
     */
    fun mayMakeKey(): Boolean = nothingStored()

    /** Really no photos or videos: not when the folder itself can't be read. */
    private fun nothingStored(): Boolean = dir.listFiles() != null && stored().isEmpty()

    private fun open(f: File): List<VaultEntry> {
        val raw = f.readBytes()
        val plain = if (f == legacyIndex) raw else patiently { key.decrypt(raw) }
        return json.decodeFromString<List<VaultEntry>>(plain.decodeToString())
    }

    /** Lists put aside by versions before this one, or by [moveAside]; oldest first. */
    private fun setAside(): List<File> =
        dir.listFiles().orEmpty().filter { ASIDE.matches(it.name) }.sortedBy { ASIDE.find(it.name)!!.groupValues[1].toLongOrNull() ?: 0 }

    private fun moveAside(f: File) {
        var time = System.currentTimeMillis()
        while (File(dir, "index.unreadable-$time.bin").exists()) time++
        if (!f.renameTo(File(dir, "index.unreadable-$time.bin"))) throw IOException("rename failed")
    }

    /** The ids of all photos and videos that are really there, in either format. */
    private fun stored(): Set<String> = dir.listFiles().orEmpty().mapNotNullTo(LinkedHashSet()) { f ->
        val id = f.name.removeSuffix(".gcv").takeIf { it != f.name } ?: f.name.removeSuffix(".bin").takeIf { it != f.name }
        id?.takeIf { runCatching { UUID.fromString(it) }.isSuccess }
    }

    /** What the files say about themselves: the name is lost, the rest isn't. Only those that open. */
    private fun found(ids: Set<String>): List<VaultEntry> = ids.mapNotNull { id ->
        runCatching {
            val f = VaultConversion.chunkedFile(dir, id)
            val (size, head) = ChunkedReader.open(f, files).use { r -> r.size to ByteArray(16).also { r.read(0, it, 0, 16) } }
            val (mime, ending) = kindOf(head)
            VaultEntry(id, "${id.take(8)}.$ending", mime, f.lastModified(), size, 0, 0)
        }.getOrNull()
    }.sortedBy { it.date }

    private enum class KeyState { Works, NotNow, Gone }

    /** Asks the secure storage about the key itself. */
    private fun keyState(): KeyState {
        try {
            if (!patiently { key.exists() || throw NoKey() }) return KeyState.NotNow
            val probe = ByteArray(16).also(SecureRandom()::nextBytes)
            if (patiently { key.decrypt(key.encrypt(probe, false)) }.contentEquals(probe)) {
                failing.delete()
                return KeyState.Works
            }
        } catch (_: NoKey) {
            return KeyState.Gone
        } catch (_: Exception) {
        }
        // It's there but fails. That can pass, also when it takes a restart of the phone.
        val now = bootCount()
        val since = runCatching { failing.readText().toInt() }.getOrNull()
        if (since == null) runCatching { failing.writeText(now.toString()) }
        return if (since != null && since != now) KeyState.Gone else KeyState.NotNow
    }

    /** The secure storage is sometimes busy for a moment: asks again before giving up. */
    private inline fun <T> patiently(block: () -> T): T {
        for (wait in RETRY_MS) {
            try {
                return block()
            } catch (_: Exception) {
                pause(wait)
            }
        }
        return block()
    }

    private class NoKey : Exception()

    companion object {
        private val RETRY_MS = longArrayOf(150, 600)
        private val ASIDE = Regex("""index\.unreadable-(\d+)\.bin""")

        /** The kind of file by its first bytes. */
        internal fun kindOf(head: ByteArray): Pair<String, String> {
            fun at(i: Int, s: String) = s.indices.all { head.getOrNull(i + it) == s[it].code.toByte() }
            return when {
                at(1, "PNG") -> "image/png" to "png"
                at(0, "GIF8") -> "image/gif" to "gif"
                at(0, "RIFF") && at(8, "WEBP") -> "image/webp" to "webp"
                at(4, "ftyp") && (at(8, "hei") || at(8, "hev") || at(8, "mif1") || at(8, "msf1")) -> "image/heic" to "heic"
                at(4, "ftypavif") -> "image/avif" to "avif"
                at(4, "ftyp") -> "video/mp4" to "mp4"
                head.size > 3 && head[0] == 0x1A.toByte() && head[1] == 0x45.toByte() && head[2] == 0xDF.toByte() -> "video/webm" to "webm"
                else -> "image/jpeg" to "jpg"
            }
        }
    }
}
