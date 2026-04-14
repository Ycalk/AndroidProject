package com.example.androidproject

import android.app.Application
import com.example.androidproject.di.AppContainer

class MuseumApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}