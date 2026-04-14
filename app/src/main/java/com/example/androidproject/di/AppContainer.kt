package com.example.androidproject.di

import android.content.Context
import com.example.androidproject.data.MuseumRepositoryImpl
import com.example.androidproject.data.local.FilterPreferences
import com.example.androidproject.data.local.MuseumDatabase
import com.example.androidproject.data.local.ProfilePreferences
import com.example.androidproject.data.network.RetrofitInstance
import com.example.androidproject.domain.MuseumRepository
import com.example.androidproject.domain.ProfileRepository

class AppContainer(context: Context) {
    val database = MuseumDatabase.getDatabase(context)
    val filterPreferences = FilterPreferences(context)
    val filterBadgeCache = FilterBadgeCache()

    val repository: MuseumRepository by lazy {
        MuseumRepositoryImpl(RetrofitInstance.api, database.favoriteDao())
    }

    val profilePreferences = ProfilePreferences(context)
    val profileRepository: ProfileRepository by lazy {
        com.example.androidproject.data.ProfileRepositoryImpl(profilePreferences)
    }
}