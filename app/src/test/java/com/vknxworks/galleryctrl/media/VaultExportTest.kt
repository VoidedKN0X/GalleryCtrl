package com.vknxworks.galleryctrl.media

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.File

/** Reads an export that GalleryCtrl for Linux's own code wrote: Hello.jpg ("hello", its thumbnail too) and 70,000 random bytes. */
class VaultExportTest {
    private val export = javaClass.getResourceAsStream("/vault-export.gcvault")!!.readBytes()
    private val password get() = "Gr\u00fc\u00dfe 1234".toCharArray()
    private val scratch = File.createTempFile("export", ".tmp")
    private val stored = ArrayList<Triple<VaultExportReader.Details, ByteArray, ByteArray>>()

    private fun bringIn(bytes: ByteArray, known: Set<String> = emptySet(), pass: CharArray = password): ImportResult {
        stored.clear()
        return VaultExportReader.open(bytes.inputStream(), pass).use { x ->
            importExport(x, scratch, { it.name in known }) { d, t, f -> stored.add(Triple(d, t, f.inputStream().readBytes())) }
        }.also { assertFalse(scratch.exists()) }
    }

    @Test fun `everything in it comes in as it was`() {
        assertEquals(ImportResult(added = 2), bringIn(export))
        val (hello, noise) = stored
        assertEquals(VaultExportReader.Details("Hello.jpg", "image/jpeg", 1_766_000_000_000, 5, 4, 3), hello.first)
        assertArrayEquals("hello".toByteArray(), hello.second)
        assertArrayEquals("hello".toByteArray(), hello.third)
        assertEquals("Noise.jpg", noise.first.name)
        assertEquals(0, noise.second.size)
        assertEquals(70_000, noise.third.size)
    }

    @Test fun `what is already there is skipped`() {
        assertEquals(ImportResult(added = 1, already = 1), bringIn(export, known = setOf("Hello.jpg")))
        assertEquals(listOf("Noise.jpg"), stored.map { it.first.name })
    }

    @Test fun `a wrong password or another file is refused`() {
        assertThrows(WrongExportPasswordException::class.java) { bringIn(export, pass = "Grusse 1234".toCharArray()) }
        for (other in listOf(ByteArray(0), "hello".toByteArray(), ByteArray(5000) { 7 }, export.clone().also { it[4] = 2 })) {
            assertThrows(NotAnExportException::class.java) { bringIn(other) }
        }
    }

    @Test fun `a file that stops too early keeps what was whole`() {
        assertEquals(ImportResult(added = 1, complete = false), bringIn(export.copyOf(export.size - 5000)))
        // Everything is there, only the closing count is missing.
        assertEquals(ImportResult(added = 2, complete = false), bringIn(export.copyOf(export.size - 40)))
    }

    @Test fun `a damaged photo is left out and the rest comes in`() {
        val bad = export.clone().also { it[it.size - 20_000] = (it[it.size - 20_000] + 1).toByte() }
        assertEquals(ImportResult(added = 1, damaged = 1), bringIn(bad))
        assertEquals(listOf("Hello.jpg"), stored.map { it.first.name })
    }
}
