package com.vknxworks.galleryctrl.media

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MediaOrderTest {
    /** id, the date it shows under (ms), whether the file itself says when it was taken. */
    private data class Row(val id: Long, val date: Long, val taken: Boolean)

    private val order = MediaOrder.newestFirst<Row>({ it.date }, { it.id })

    @Test fun `newest first, whether or not the file has a date taken`() {
        val day = 86_400_000L
        val rows = listOf(
            Row(1, 10 * day, taken = true),   // an old photo
            Row(2, 400 * day, taken = true),  // last year's photo
            Row(3, 800 * day, taken = false), // today's screenshot: only a date added
            Row(4, 799 * day, taken = true),  // yesterday's photo
            Row(5, 500 * day, taken = false), // a download from a while ago
        )
        // What the media library returns for "datetaken, date_added DESC": no date taken first, then oldest first.
        val asTheLibraryGaveThem = rows.sortedWith(compareBy<Row> { it.taken }.thenBy { if (it.taken) it.date else -it.date })
        assertEquals(listOf(3L, 5L, 1L, 2L, 4L), asTheLibraryGaveThem.map { it.id })
        assertEquals(listOf(3L, 4L, 5L, 2L, 1L), asTheLibraryGaveThem.sortedWith(order).map { it.id })
    }

    @Test fun `the same moment keeps the one added last first`() {
        val burst = listOf(Row(7, 1_000, true), Row(9, 1_000, true), Row(8, 1_000, true))
        assertEquals(listOf(9L, 8L, 7L), burst.sortedWith(order).map { it.id })
    }

    @Test fun `the query gives every column its own direction`() {
        // "datetaken, date_added DESC" would sort the date taken oldest first.
        val parts = MediaOrder.SQL.split(",").map { it.trim() }
        assertEquals(3, parts.size)
        assertTrue(parts.all { it.endsWith(" DESC") })
        assertEquals("datetaken DESC", parts[0])
    }
}
