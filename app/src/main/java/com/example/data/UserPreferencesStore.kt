package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.netajiDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "netaji_archival_prefs"
)

data class StoredUserPreferences(
    val language: AppLanguage = AppLanguage.HINDI,
    val speechRate: Float = 1.0f,
    val completedChapterIds: Set<String> = emptySet(),
    val showDirectorCues: Boolean = false,
    val selectedThumbnailPresetId: String = "thumb_hi"
)

class UserPreferencesStore(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("selected_language")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val COMPLETED_CHAPTERS = stringSetPreferencesKey("completed_chapters")
        val SHOW_DIRECTOR_CUES = booleanPreferencesKey("show_director_cues")
        val THUMBNAIL_PRESET = stringPreferencesKey("thumbnail_preset_id")
    }

    val preferencesFlow: Flow<StoredUserPreferences> = context.netajiDataStore.data.map { prefs ->
        val langCode = prefs[Keys.LANGUAGE] ?: AppLanguage.HINDI.code
        val language = if (langCode == AppLanguage.ENGLISH.code) {
            AppLanguage.ENGLISH
        } else {
            AppLanguage.HINDI
        }
        StoredUserPreferences(
            language = language,
            speechRate = (prefs[Keys.SPEECH_RATE] ?: 1.0f).coerceIn(0.75f, 1.5f),
            completedChapterIds = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet(),
            showDirectorCues = prefs[Keys.SHOW_DIRECTOR_CUES] ?: false,
            selectedThumbnailPresetId = prefs[Keys.THUMBNAIL_PRESET] ?: "thumb_hi"
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.netajiDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.netajiDataStore.edit { prefs ->
            prefs[Keys.SPEECH_RATE] = rate.coerceIn(0.75f, 1.5f)
        }
    }

    suspend fun markChapterCompleted(chapterId: String) {
        context.netajiDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet()
            prefs[Keys.COMPLETED_CHAPTERS] = current + chapterId
        }
    }

    suspend fun toggleChapterCompleted(chapterId: String) {
        context.netajiDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet()
            prefs[Keys.COMPLETED_CHAPTERS] = if (chapterId in current) {
                current - chapterId
            } else {
                current + chapterId
            }
        }
    }

    suspend fun setShowDirectorCues(show: Boolean) {
        context.netajiDataStore.edit { prefs ->
            prefs[Keys.SHOW_DIRECTOR_CUES] = show
        }
    }

    suspend fun setSelectedThumbnailPreset(presetId: String) {
        context.netajiDataStore.edit { prefs ->
            prefs[Keys.THUMBNAIL_PRESET] = presetId
        }
    }
}
