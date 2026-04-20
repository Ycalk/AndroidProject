package com.example.androidproject.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("settings")

class FilterPreferences(private val context: Context) {

    companion object {
        val QUERY_KEY = stringPreferencesKey("search_query")
        val HAS_IMAGES_KEY = booleanPreferencesKey("has_images")
    }

    val filterFlow: Flow<FilterSettings> = context.dataStore.data.map { preferences ->
        FilterSettings(
            query = preferences[QUERY_KEY] ?: "",
            hasImages = preferences[HAS_IMAGES_KEY] ?: true
        )
    }

    suspend fun saveFilters(query: String, hasImages: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[QUERY_KEY] = query
            preferences[HAS_IMAGES_KEY] = hasImages
        }
    }
}

data class FilterSettings(val query: String, val hasImages: Boolean)