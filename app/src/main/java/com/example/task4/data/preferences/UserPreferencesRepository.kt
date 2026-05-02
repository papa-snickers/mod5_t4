package com.example.task4.data.preferences

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class UserPreferencesRepository(
    private val dataStore: DataStore<Preferences>
) {
    private companion object {
        val USE_GREEN_COLOR = booleanPreferencesKey("use_green_color")
    }

    val useGreenColor: Flow<Boolean> = dataStore.data
        .catch {
            if (it is IOException) {
                Log.e("DataStore", "Error reading preferences", it)
                emit(emptyPreferences())
            } else {
                throw it
            }
        }
        .map { preferences ->
            preferences[USE_GREEN_COLOR] ?: false
        }

    suspend fun saveColorPreference(useGreen: Boolean) {
        dataStore.edit { preferences ->
            preferences[USE_GREEN_COLOR] = useGreen
        }
    }
}