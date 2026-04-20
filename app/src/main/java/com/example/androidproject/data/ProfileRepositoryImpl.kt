package com.example.androidproject.data

import com.example.androidproject.data.local.ProfilePreferences
import com.example.androidproject.data.local.UserProfile
import com.example.androidproject.domain.ProfileRepository
import kotlinx.coroutines.flow.Flow

class ProfileRepositoryImpl(private val preferences: ProfilePreferences) : ProfileRepository {
    override fun getProfile(): Flow<UserProfile> = preferences.profileFlow
    override suspend fun saveProfile(profile: UserProfile) = preferences.saveProfile(profile)
}