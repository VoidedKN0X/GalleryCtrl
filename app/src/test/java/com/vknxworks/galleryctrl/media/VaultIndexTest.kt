package com.vknxworks.galleryctrl.media

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.io.IOException
import java.security.SecureRandom
import java.util.UUID
import javax.crypto.AEADBadTagException
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

/** A list that can't be opened: nothing may be lost, replaced or shown as empty because of it. */
class VaultIndexTest {
    @get:Rule val tmp = TemporaryFolder()
    private lateinit var dir: File
    private val phone = Phone()

    /** The phone's secure storage, which fails on demand. */
    private class Phone : VaultKey, KeyWrapper {
        var key: ByteArray? = ByteArray(32).also(SecureRandom()::nextBytes)
        var failures = 0
        var missing = 0
        var asked = 0
        var failOn = emptySet<Int>()
        var made = 0
        var boot = 7

        /** The key is there, but can't be used any more. */
        var dead = false

        private fun find(): ByteArray? {
            if (++asked in failOn) throw IOException("no answer")
            if (failures > 0) { failures--; throw IOException("no answer") }
            if (missing > 0) { missing--; return null }
            if (dead) throw java.security.UnrecoverableKeyException()
            return key
        }

        private fun crypt(mode: Int, k: ByteArray, iv: ByteArray, data: ByteArray) = Cipher.getInstance("AES/GCM/NoPadding").run {
            init(mode, SecretKeySpec(k, "AES"), GCMParameterSpec(128, iv))
            doFinal(data)
        }

        override fun encrypt(plain: ByteArray, mayMake: Boolean): ByteArray {
            val k = usableKey(mayMake, ::find, {}, { it is IOException }, { ByteArray(32).also(SecureRandom()::nextBytes).also { key = it; made++; dead = false } })
            val iv = ByteArray(12).also(SecureRandom()::nextBytes)
            return iv + crypt(Cipher.ENCRYPT_MODE, k, iv, plain)
        }

        override fun decrypt(sealed: ByteArray): ByteArray {
            if (sealed.size < 28) throw AEADBadTagException()
            return crypt(Cipher.DECRYPT_MODE, find() ?: throw IOException("no key"), sealed.copyOf(12), sealed.copyOfRange(12, sealed.size))
        }

        override fun exists() = find() != null
        var mayMake: () -> Boolean = { false }
        override fun wrap(key: ByteArray) = encrypt(key, mayMake())
        override fun unwrap(wrapped: ByteArray) = decrypt(wrapped)
    }

    private fun index() = VaultIndex(dir, phone, phone, { phone.boot }, pause = {})

    private fun photo(name: String): VaultEntry {
        val id = UUID.randomUUID().toString()
        VaultFormat.writeFile(File(dir, "$id.gcv"), phone) { it.write(name.toByteArray()) }
        return VaultEntry(id, name, "image/jpeg", 1, name.length.toLong(), 0, 0)
    }

    private fun saved(vararg entries: VaultEntry) = index().run { load(); save(entries.toList()) }
    private fun files() = dir.listFiles()!!.filter { it.name != "key.failing" }.associate { it.name to it.readBytes().contentHashCode() }
    private fun aside(time: Long) = File(dir, "index.unreadable-$time.bin")
    private val main get() = File(dir, "index.bin")

    @Before fun setUp() { dir = tmp.newFolder("vault") }

    @Test fun `one failure at the start is asked again and changes nothing`() {
        val a = photo("a"); saved(a)
        val before = files()
        phone.failures = 1
        val l = index().load()
        assertEquals(VaultState.Ready, l.state)
        assertEquals(listOf(a), l.entries)
        assertEquals(before, files())
    }

    @Test fun `the storage saying once that there is no key changes nothing and makes no key`() {
        val a = photo("a"); saved(a)
        val before = files()
        phone.missing = 1
        assertEquals(listOf(a), index().load().entries)
        assertEquals(0, phone.made)
        assertEquals(before, files())
    }

    @Test fun `while it fails nothing is written, and it opens again by itself later`() {
        val a = photo("a"); saved(a)
        val before = files()
        val index = index()
        phone.failures = 1000
        val l = index.load()
        assertEquals(VaultState.NotNow, l.state)
        assertEquals(1, l.closed)
        assertTrue(runCatching { index.save(emptyList()) }.isFailure)
        assertEquals(VaultState.NotNow, index.load().state)
        assertEquals(before, files())
        phone.failures = 0
        assertEquals(listOf(a), index.load().entries)
        assertEquals(before, files())
        assertFalse(File(dir, "key.failing").exists())
    }

    @Test fun `failing again right after the key was found to work doesn't make the list damaged`() {
        val a = photo("a"); saved(a)
        val before = files()
        // Three tries for the list, three questions about the key itself, three more for the list.
        phone.asked = 0
        phone.failOn = setOf(1, 2, 3, 7, 8, 9)
        assertEquals(VaultState.NotNow, index().load().state)
        assertEquals(before, files())
        assertEquals(listOf(a), index().load().entries)
    }

    @Test fun `failing also after a restart of the phone counts as lost, and still nothing is touched`() {
        saved(photo("a"))
        val before = files()
        phone.failures = 1000
        assertEquals(VaultState.NotNow, index().load().state)
        phone.boot++
        assertEquals(VaultState.Lost, index().load().state)
        assertEquals(before, files())
        phone.failures = 0
        assertEquals(1, index().load().entries.size)
    }

    @Test fun `a key that is really gone is said, never replaced`() {
        saved(photo("a"), photo("b"))
        val before = files()
        val old = phone.key
        phone.key = null
        val l = index().load()
        assertEquals(VaultState.Lost, l.state)
        assertEquals(2, l.closed)
        assertFalse(index().mayMakeKey())
        assertEquals(0, phone.made)
        assertEquals(before, files())
        phone.key = old
        assertEquals(2, index().load().entries.size)
    }

    @Test fun `a key replaced by another one is lost, not an empty vault`() {
        saved(photo("a"))
        val before = files()
        phone.key = ByteArray(32) { 5 }
        val l = index().load()
        assertEquals(VaultState.Lost, l.state)
        assertEquals(1, l.closed)
        assertEquals(before, files())
    }

    @Test fun `a list put aside by an older version comes back`() {
        val a = photo("a"); saved(a)
        main.renameTo(aside(5))
        assertEquals(listOf(a), index().load().entries)
        assertEquals(listOf(a), index().load().entries)
        assertFalse(aside(5).exists())
        assertTrue(main.exists())
    }

    @Test fun `it is merged with a newer list, nothing doubled, and nothing deleted comes back`() {
        val a = photo("a"); val b = photo("b"); val gone = photo("gone")
        saved(a, b, gone)
        main.copyTo(aside(5))
        main.renameTo(aside(6))
        val c = photo("c")
        phone.run { main.writeBytes(encrypt(kotlinx.serialization.json.Json.encodeToString(listOf(b.copy(name = "newer"), c)).encodeToByteArray(), false)) }
        File(dir, "${gone.id}.gcv").delete()
        val l = index().load()
        assertEquals(listOf("a", "newer", "c"), l.entries.map { it.name })
        assertEquals(l.entries, index().load().entries)
        assertFalse(aside(5).exists() || aside(6).exists())
    }

    @Test fun `a list put aside that doesn't open yet stays, also when the newer one opens`() {
        val a = photo("a"); saved(a)
        main.renameTo(aside(5))
        phone.failures = 1000
        val before = files()
        assertEquals(VaultState.NotNow, index().load().state)
        assertEquals(before, files())
        phone.failures = 0
        assertEquals(listOf(a), index().load().entries)
    }

    @Test fun `photos from another key stay stored and are counted, next to newer ones that open`() {
        saved(photo("old"))
        main.renameTo(aside(5))
        phone.key = ByteArray(32) { 5 }
        val b = photo("b")
        phone.run { main.writeBytes(encrypt(kotlinx.serialization.json.Json.encodeToString(listOf(b)).encodeToByteArray(), false)) }
        val before = files()
        val l = index().load()
        assertEquals(VaultState.Ready, l.state)
        assertEquals(listOf(b), l.entries)
        assertEquals(1, l.closed)
        assertEquals(before, files())
    }

    @Test fun `a damaged list is made again from the photos themselves, and the damaged one is kept`() {
        val png = photo("\u0000PNG rest"); val b = photo("b"); saved(png, b)
        val broken = main.readBytes().also { it[20] = (it[20] + 1).toByte() }
        main.writeBytes(broken)
        val l = index().load()
        assertEquals(VaultState.Ready, l.state)
        assertEquals(setOf(png.id, b.id), l.entries.map { it.id }.toSet())
        assertEquals("image/png", l.entries.first { it.id == png.id }.mime)
        assertArrayEquals(broken, dir.listFiles()!!.single { it.name.startsWith("index.unreadable-") }.readBytes())
        assertEquals(2, index().load().entries.size)
    }

    @Test fun `a photo left by an add that was cut off is listed again, one that doesn't open is counted`() {
        val a = photo("a"); saved(a)
        val stray = photo("stray")
        val half = UUID.randomUUID().toString()
        File(dir, "$half.gcv").writeBytes(byteArrayOf(1, 2, 3))
        val old = UUID.randomUUID().toString()
        File(dir, "$old.bin").writeBytes(ByteArray(40))
        val before = files().filterKeys { it != "index.bin" }
        val l = index().load()
        assertEquals(VaultState.Ready, l.state)
        assertEquals(setOf(a.id, stray.id), l.entries.map { it.id }.toSet())
        assertTrue(a in l.entries)
        assertEquals(2, l.closed)
        assertEquals(before, files().filterKeys { it != "index.bin" })
        // The same at the next start: nothing twice.
        assertEquals(l.entries, index().load().entries)
        assertEquals(0, phone.made)
    }

    @Test fun `photos without any list are shown, not an empty vault`() {
        val a = photo("a"); val b = photo("b")
        val old = UUID.randomUUID().toString()
        File(dir, "$old.bin").writeBytes(ByteArray(40))
        val before = files()
        // Not while the key doesn't answer, and nothing is written then.
        phone.failures = 1000
        val not = index().load()
        assertEquals(VaultState.NotNow, not.state)
        assertEquals(3, not.closed)
        assertEquals(before, files())
        phone.failures = 0
        val l = index().load()
        assertEquals(VaultState.Ready, l.state)
        assertEquals(setOf(a.id, b.id), l.entries.map { it.id }.toSet())
        assertEquals(1, l.closed)
        assertEquals(before, files().filterKeys { it != "index.bin" })
        assertEquals(l.entries, index().load().entries)
        // The same names with another key: counted, not called empty, and still nothing deleted.
        main.delete()
        phone.key = ByteArray(32)
        val other = index().load()
        assertTrue(other.entries.isEmpty())
        assertEquals(3, other.closed)
        assertEquals(before, files())
        assertEquals(0, phone.made)
    }

    @Test fun `photos in a list that doesn't open yet are only counted, so that they keep their names`() {
        val a = photo("holiday.jpg"); saved(a)
        main.renameTo(aside(5))
        val b = photo("b")
        phone.run { main.writeBytes(encrypt(kotlinx.serialization.json.Json.encodeToString(listOf(b)).encodeToByteArray(), false)) }
        val before = files()
        // Every try for the list set aside fails, at first and after the key itself was found to work.
        phone.asked = 0
        phone.failOn = setOf(1, 2, 3, 8, 9, 10)
        val now = index().load()
        assertEquals(VaultState.Ready, now.state)
        assertEquals(listOf(b), now.entries)
        assertEquals(1, now.closed)
        assertEquals(before, files())
        phone.failOn = emptySet()
        assertEquals(setOf(a, b), index().load().entries.toSet())
    }

    @Test fun `a list that can't be written leaves the old one, and nothing is deleted`() {
        val a = photo("a"); saved(a)
        val before = files()
        val index = index()
        index.load()
        phone.failures = 1000
        var deleted = false
        assertTrue(runCatching { index.save(emptyList()) { deleted = true } }.isFailure)
        assertFalse(deleted)
        phone.failures = 0
        assertEquals(before, files())
    }

    @Test fun `ended while the list is being saved, the old list still counts`() {
        val a = photo("a"); val b = photo("b"); saved(a, b)
        val before = files()
        val index = index()
        index.load()
        // The app ends with the new list written next to the old one, whole or half.
        assertTrue(runCatching { index.save(listOf(a)) { throw InterruptedException() } }.isFailure)
        assertEquals(before, files())
        for (left in listOf(byteArrayOf(1, 2, 3), main.readBytes())) {
            File(dir, "index.bin.tmp").writeBytes(left)
            assertEquals(listOf(a, b), index().load().entries)
        }
    }

    @Test fun `an empty vault makes its key at the first photo only`() {
        phone.key = null
        val index = index()
        assertEquals(VaultState.Ready, index.load().state)
        assertEquals(0, phone.made)
        assertTrue(index.mayMakeKey())
        phone.mayMake = index::mayMakeKey
        index.save(listOf(photo("a")))
        assertEquals(1, phone.made)
        assertFalse(index.mayMakeKey())
        assertEquals(1, index().load().entries.size)
    }

    @Test fun `a vault that was emptied again is empty, also when its key is lost, and takes photos again`() {
        val a = photo("a")
        saved(a)
        index().run { load(); save(emptyList()) { File(dir, "${a.id}.gcv").delete() } }
        aside(5).writeBytes(main.readBytes())
        phone.dead = true
        val before = files()
        val index = index()
        val l = index.load()
        assertEquals(VaultState.Ready, l.state)
        assertEquals(0, l.closed)
        assertEquals(before, files())
        assertEquals(0, phone.made)
        phone.mayMake = index::mayMakeKey
        val b = photo("b")
        assertEquals(1, phone.made)
        assertFalse(index.mayMakeKey())
        index.save(listOf(b))
        assertEquals(1, phone.made)
        assertEquals(listOf(b), index().load().entries)
        // With a photo in it, a key that fails is never replaced.
        phone.dead = true
        assertEquals(VaultState.NotNow, index().load().state)
        assertFalse(index().mayMakeKey())
    }

    @Test fun `an emptied vault keeps its key while the storage is only busy`() {
        val a = photo("a")
        saved(a)
        index().run { load(); save(emptyList()) { File(dir, "${a.id}.gcv").delete() } }
        val index = index()
        phone.failures = 1000
        assertEquals(VaultState.Ready, index.load().state)
        phone.mayMake = index::mayMakeKey
        assertTrue(runCatching { photo("b") }.isFailure)
        assertEquals(0, phone.made)
        phone.failures = 0
        dir.listFiles()!!.filter { it.name.endsWith(".gcv") || it.name.endsWith(".tmp") }.forEach { it.delete() }
        val b = photo("c")
        index.save(listOf(b))
        assertEquals(0, phone.made)
        assertEquals(listOf(b), index().load().entries)
    }

    @Test fun `added to an emptied vault with a new key and cut off before the list was written, the photo is listed`() {
        val a = photo("a")
        saved(a)
        index().run { load(); save(emptyList()) { File(dir, "${a.id}.gcv").delete() } }
        phone.dead = true
        val index = index()
        index.load()
        phone.mayMake = index::mayMakeKey
        val b = photo("b")
        val l = index().load()
        assertEquals(VaultState.Ready, l.state)
        assertEquals(listOf(b.id), l.entries.map { it.id })
    }

    @Test fun `an add whose list can't be written leaves no copy, unless the original is gone`() {
        val a = photo("a"); saved(a)
        val index = index().apply { load() }
        val before = files()
        val b = photo("b"); val c = photo("c"); val d = photo("d")
        File(dir, "${b.id}.thumb").writeText("t")
        phone.failures = 1000
        val asked = ArrayList<String>()
        val failed = runCatching {
            index.saveAdded(listOf(a, b, c, d), listOf(b.id, c.id, d.id)) { asked += it; if (it == d.id) throw IOException("can't be asked") else it == b.id }
        }
        assertTrue(failed.isFailure)
        assertEquals(listOf(b.id, c.id, d.id), asked)
        assertEquals(before.keys + "${c.id}.gcv" + "${d.id}.gcv", files().keys)
        phone.failures = 0
        // What may be the only one left is listed again from the file; the rest is as it was.
        assertEquals(setOf(a.id, c.id, d.id), index().load().entries.map { it.id }.toSet())
    }

    @Test fun `the same content is known by its sum, also when it is read in pieces`() {
        val bytes = ByteArray(200_000) { it.toByte() }
        val out = java.io.ByteArrayOutputStream()
        val sum = copyHashed(object : java.io.ByteArrayInputStream(bytes) { override fun read(b: ByteArray, off: Int, len: Int) = super.read(b, off, minOf(len, 777)) }, out)
        assertArrayEquals(bytes, out.toByteArray())
        assertArrayEquals(sum, copyHashed(bytes.inputStream(), null))
        assertFalse(sum.contentEquals(copyHashed(bytes.copyOf(199_999).inputStream(), null)))
        assertFalse(sum.contentEquals(copyHashed(ByteArray(0).inputStream(), null)))
    }

    @Test fun `an add whose list is written asks nothing and keeps everything`() {
        val a = photo("a")
        val index = index().apply { load() }
        index.saveAdded(listOf(a), listOf(a.id)) { error("not asked") }
        assertEquals(listOf(a), index().load().entries)
    }

    @Test fun `a lost key only makes way for a new one while the vault is empty and the storage isn't busy`() {
        class Busy : Exception()
        fun key(mayMake: Boolean, old: String?, find: Exception? = null, use: Exception? = null) = runCatching {
            usableKey(mayMake, { find?.let { throw it }; old }, { use?.let { e -> throw e } }, { it is Busy }, { "new" })
        }.getOrElse { it.javaClass.simpleName }
        val lost = java.security.UnrecoverableKeyException()
        for (empty in listOf(true, false)) assertEquals("old", key(empty, "old"))
        assertEquals("new", key(true, null))
        assertEquals("new", key(true, "old", use = lost))
        assertEquals("new", key(true, "old", find = lost))
        assertEquals("Busy", key(true, "old", use = Busy()))
        assertEquals("Busy", key(true, "old", find = Busy()))
        assertEquals("IOException", key(false, null))
        assertEquals("UnrecoverableKeyException", key(false, "old", find = lost))
    }

    @Test fun `the plain list of the first versions is still taken over`() {
        val a = photo("a")
        File(dir, "index.json").writeText(kotlinx.serialization.json.Json.encodeToString(listOf(a)))
        assertEquals(listOf(a), index().load().entries)
        assertFalse(File(dir, "index.json").exists())
        assertEquals(listOf(a), index().load().entries)
    }
}
