package com.vknxworks.galleryctrl.media

import android.provider.MediaStore

/**
 * The order of the library: newest first, by the date a photo or video shows under (the date it was taken, or
 * the date it was added when the file doesn't say when it was taken).
 *
 * The media library can't sort like that by itself. Its "sort columns" with one direction for all of them
 * (ContentResolver.QUERY_ARG_SORT_COLUMNS + QUERY_ARG_SORT_DIRECTION) only applies the direction to the LAST
 * column: "datetaken, date_added DESC" sorts by the date taken oldest first, with every file without one
 * (screenshots, downloads, most videos) ahead of them. So the query asks for each column newest first in so
 * many words ([SQL]), which already puts dated photos in the right order, and the list is then put in its final
 * order here ([newestFirst]), where photos with and without a date taken are compared by the same date.
 */
object MediaOrder {
    /** ORDER BY for the first read: every column with its own direction. */
    const val SQL: String =
        MediaStore.MediaColumns.DATE_TAKEN + " DESC, " + MediaStore.MediaColumns.DATE_ADDED + " DESC, " + MediaStore.MediaColumns._ID + " DESC"

    /** Newest first by [date] (ms), and for the same moment the one added last (the higher [id]) first. */
    fun <T> newestFirst(date: (T) -> Long, id: (T) -> Long): Comparator<T> =
        Comparator { a, b ->
            val byDate = date(b).compareTo(date(a))
            if (byDate != 0) byDate else id(b).compareTo(id(a))
        }

    val ITEMS: Comparator<MediaItem> = newestFirst({ it.date }, { it.id })
}
