package com.example.androidproject.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.androidproject.data.local.FilterPreferences
import com.example.androidproject.di.FilterBadgeCache
import com.example.androidproject.domain.MuseumRepository
import com.example.profile.viewmodel.ProfileViewModel

class MuseumViewModelFactory(
    private val repository: MuseumRepository,
    private val filterPreferences: FilterPreferences,
    private val filterBadgeCache: FilterBadgeCache,
    private val profileRepository: com.example.profile.domain.ProfileRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MuseumViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MuseumViewModel(repository, filterPreferences, filterBadgeCache) as T
        }
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProfileViewModel(profileRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}