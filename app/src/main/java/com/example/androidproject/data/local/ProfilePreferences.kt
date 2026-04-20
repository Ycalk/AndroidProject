package com.example.androidproject.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.profileDataStore by preferencesDataStore("profile_settings")

data class UserProfile(
    val name: String = "",
    val photoUri: String = "",
    val resumeUrl: String = "",
    val favoriteTime: String = ""
)

class ProfilePreferences(private val context: Context) {
    companion object {
        val NAME_KEY = stringPreferencesKey("profile_name")
        val PHOTO_URI_KEY = stringPreferencesKey("profile_photo_uri")
        val RESUME_URL_KEY = stringPreferencesKey("profile_resume_url")
        val FAVORITE_TIME_KEY = stringPreferencesKey("profile_favorite_time")
    }

    val profileFlow: Flow<UserProfile> = context.profileDataStore.data.map { preferences ->
        UserProfile(
            name = preferences[NAME_KEY] ?: "",
            photoUri = preferences[PHOTO_URI_KEY] ?: "",
            resumeUrl = preferences[RESUME_URL_KEY] ?: "",
            favoriteTime = preferences[FAVORITE_TIME_KEY] ?: ""
        )
    }

    suspend fun saveProfile(profile: UserProfile) {
        context.profileDataStore.edit { preferences ->
            preferences[NAME_KEY] = profile.name
            preferences[PHOTO_URI_KEY] = profile.photoUri
            preferences[RESUME_URL_KEY] = profile.resumeUrl
            preferences[FAVORITE_TIME_KEY] = profile.favoriteTime
        }
    }
}