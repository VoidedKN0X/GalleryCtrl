package com.vknxworks.galleryctrl.data.settings

import android.content.Context
import android.content.Intent
import androidx.annotation.StringRes
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.vknxworks.galleryctrl.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.io.File
import java.io.IOException

/** Only for [SettingsRepository.safe]: nothing else reads or writes it. */
private val Context.appDataStore: DataStore<Preferences> by preferencesDataStore(name = "galleryctrl")

/** How long GalleryCtrl can be in the background before the app lock asks again (-1: only after a restart). */
enum class LockTimeout(@StringRes val label: Int, val millis: Long) {
    IMMEDIATELY(R.string.lock_again_immediately, 0L),
    MINUTE_1(R.string.lock_again_1m, 60_000L),
    MINUTES_5(R.string.lock_again_5m, 5 * 60_000L),
    MINUTES_15(R.string.lock_again_15m, 15 * 60_000L),
    HOUR_1(R.string.lock_again_1h, 60 * 60_000L),
    RESTART(R.string.lock_again_restart, -1L),
}

enum class SlideInterval(@StringRes val label: Int, val seconds: Int) {
    S2(R.string.slide_2, 2), S4(R.string.slide_4, 4), S8(R.string.slide_8, 8),
}

data class AppSettings(
    val columns: Int = 4,
    val onThisDay: Boolean = true,
    val slideInterval: SlideInterval = SlideInterval.S4,
    /** The vault asks for the app PIN (when the app lock is on). */
    val lockVault: Boolean = true,
    val lockTimeout: LockTimeout = LockTimeout.IMMEDIATELY,
    val hideScreenshots: Boolean = false,
    val hideRecents: Boolean = false,
    /** Folders (MediaStore bucket ids) left out of Photos, Albums, search, On this day and duplicates. */
    val hiddenAlbums: Set<Long> = emptySet(),
    /** Folders shown first in Albums, in this order. */
    val pinnedAlbums: List<Long> = emptyList(),
)

class SettingsRepository(private val context: Context, scope: CoroutineScope) {
    private object K {
        val columns = intPreferencesKey("columns")
        val onThisDay = booleanPreferencesKey("on_this_day")
        val slideInterval = stringPreferencesKey("slide_interval")
        val lockVault = booleanPreferencesKey("lock_vault")
        val lockTimeout = stringPreferencesKey("lock_timeout")
        val hideScreenshots = booleanPreferencesKey("hide_screenshots")
        val hideRecents = booleanPreferencesKey("hide_recents")
        val hiddenAlbums = stringSetPreferencesKey("hidden_albums")
        /** Comma-separated bucket ids, in pin order. */
        val pinnedAlbums = stringPreferencesKey("pinned_albums")
        /** Left by versions that had the photo map; only [removeMapLeftovers] touches it. */
        val legacyMapFile = stringPreferencesKey("map_file")
    }

    /** The saved settings; while they can't be read, the defaults with everything that hides something on. */
    val safe = SafePrefs(context.appDataStore, File(context.filesDir, "datastore/galleryctrl.preferences_pb")) {
        it[K.hideScreenshots] = true
        it[K.hideRecents] = true
    }

    private val prefs: Flow<Preferences> = safe.dataOrCautious

    /** Your own settings as they are saved, or null while they can't be read. For whoever writes them down elsewhere. */
    suspend fun known(): AppSettings? = prefs.first().takeIf { it !== safe.cautious }?.toSettings()

    private val current = MutableStateFlow(safe.cautious.toSettings())
    private val read = MutableStateFlow(false)
    private val goingOn = MutableStateFlow(false)

    /** The settings; the defaults until the saved ones have been read (see [loaded]). */
    val settings: StateFlow<AppSettings> = current

    /**
     * True once the saved settings have been read from storage. Always set after [settings] got its first saved
     * value, so whoever sees `true` here also sees the saved settings (for example "Hide in screenshots").
     */
    val loaded: StateFlow<Boolean> = read

    init {
        scope.launch {
            prefs.map { it.toSettings() }.collect { s ->
                current.value = s
                read.value = true
            }
        }
    }

    private fun Preferences.toSettings() = AppSettings(
        columns = (this[K.columns] ?: 4).coerceIn(2, 6),
        onThisDay = this[K.onThisDay] ?: true,
        slideInterval = enumOr(this[K.slideInterval], SlideInterval.S4),
        lockVault = this[K.lockVault] ?: true,
        lockTimeout = enumOr(this[K.lockTimeout], LockTimeout.IMMEDIATELY),
        hideScreenshots = this[K.hideScreenshots] ?: false,
        hideRecents = this[K.hideRecents] ?: false,
        hiddenAlbums = this[K.hiddenAlbums].orEmpty().mapNotNull { it.toLongOrNull() }.toSet(),
        pinnedAlbums = this[K.pinnedAlbums].orEmpty().split(',').mapNotNull { it.trim().toLongOrNull() }.distinct(),
    )

    /**
     * The hidden folders, straight from storage: emits only once the saved settings are read, so hidden photos
     * never show for a moment at start while the settings are still loading. While they can't be read nobody knows which
     * folders are hidden: then nothing shows until you chose to go on without them ([goOnWithout]).
     */
    val hiddenAlbums: Flow<Set<Long>> = combine(prefs, goingOn) { p, goOn ->
        if (safe.unreadable.value && !goOn) null else p.toSettings().hiddenAlbums
    }.filterNotNull().distinctUntilChanged()

    /** "Show all photos" while the settings can't be read: the photos show, also those in folders that were hidden. */
    fun goOnWithout() {
        goingOn.value = true
        safe.dismissNotice()
    }

    private val _notSaved = MutableSharedFlow<Unit>(extraBufferCapacity = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    /** A change that couldn't be saved although the settings can be read: the app says so ([com.vknxworks.galleryctrl.ui.components.NotSavedNotice]). */
    val notSaved: SharedFlow<Unit> = _notSaved

    /** Saves a change. If the phone's storage fails, the change is dropped instead of closing the app, and this is false. */
    suspend fun update(transform: (AppSettings) -> AppSettings): Boolean {
        return try {
            safe.edit { p ->
                val s = transform(p.toSettings())
                p[K.columns] = s.columns
                p[K.onThisDay] = s.onThisDay
                p[K.slideInterval] = s.slideInterval.name
                p[K.lockVault] = s.lockVault
                p[K.lockTimeout] = s.lockTimeout.name
                p[K.hideScreenshots] = s.hideScreenshots
                p[K.hideRecents] = s.hideRecents
                p[K.hiddenAlbums] = s.hiddenAlbums.map { it.toString() }.toSet()
                p[K.pinnedAlbums] = s.pinnedAlbums.distinct().joinToString(",")
            }
            true
        } catch (e: IOException) {
            // The settings stay as they were.
            if (!safe.unreadable.value) _notSaved.tryEmit(Unit)
            false
        }
    }

    /**
     * One-time clean-up after the photo map was removed. Older versions saved the picked map file under "map_file"
     * and kept a persisted read grant for it; that was the only persisted URI grant GalleryCtrl ever took. If the
     * old setting is still there, every persisted grant is given back and the setting deleted, so this does nothing
     * on later starts. Call off the main thread.
     */
    suspend fun removeMapLeftovers() {
        try {
            if (!safe.data.first().contains(K.legacyMapFile)) return
            runCatching {
                val resolver = context.contentResolver
                for (grant in resolver.persistedUriPermissions) {
                    runCatching { resolver.releasePersistableUriPermission(grant.uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
                }
            }
            safe.edit { it.remove(K.legacyMapFile) }
        } catch (_: IOException) {
            // Storage failed: tried again at the next start.
        }
    }

    /** Back to the defaults, also when they couldn't be read. Throws an IOException when that didn't work. */
    suspend fun clear() = safe.wipe()
}

private inline fun <reified E : Enum<E>> enumOr(name: String?, default: E): E =
    name?.let { n -> enumValues<E>().firstOrNull { it.name == n } } ?: default
