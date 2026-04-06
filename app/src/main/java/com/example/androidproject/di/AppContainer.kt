package com.example.androidproject.di

import android.content.Context
import com.example.androidproject.data.MuseumRepositoryImpl
import com.example.androidproject.data.local.FilterPreferences
import com.example.androidproject.data.local.MuseumDatabase
import com.example.androidproject.data.network.RetrofitInstance
import com.example.androidproject.domain.MuseumRepository

class AppContainer(context: Context) {
    val database = MuseumDatabase.getDatabase(context)
    val filterPreferences = FilterPreferences(context)
    val filterBadgeCache = FilterBadgeCache()

    val repository: MuseumRepository by lazy {
        MuseumRepositoryImpl(RetrofitInstance.api, database.favoriteDao())
    }
}