package com.example.androidproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.androidproject.ui.navigation.MainScreen
import com.example.androidproject.ui.theme.AndroidProjectTheme
import com.example.androidproject.viewmodel.MuseumViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val appContainer = (application as MuseumApplication).container
        val factory = MuseumViewModelFactory(
            appContainer.repository,
            appContainer.filterPreferences,
            appContainer.filterBadgeCache,
            appContainer.profileRepository
        )

        enableEdgeToEdge()
        setContent {
            AndroidProjectTheme {
                MainScreen(factory = factory)
            }
        }
    }
}