package com.example.profile.data

import com.example.profile.data.local.ProfilePreferences
import com.example.profile.data.local.UserProfile
import com.example.profile.domain.ProfileRepository
import kotlinx.coroutines.flow.Flow

class ProfileRepositoryImpl(private val preferences: ProfilePreferences) : ProfileRepository {
    override fun getProfile(): Flow<UserProfile> = preferences.profileFlow
    override suspend fun saveProfile(profile: UserProfile) = preferences.saveProfile(profile)
}