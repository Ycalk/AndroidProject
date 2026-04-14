package com.example.androidproject.domain

import com.example.androidproject.data.MetObject
import com.example.androidproject.data.local.FavoriteArtwork
import kotlinx.coroutines.flow.Flow

interface MuseumRepository {
    suspend fun getTopArtworks(query: String, hasImages: Boolean): List<MetObject>
    suspend fun getArtworkDetails(id: Int): MetObject
    fun getFavorites(): Flow<List<FavoriteArtwork>>
    fun isFavorite(id: Int): Flow<Boolean>
    suspend fun toggleFavorite(artwork: MetObject, isCurrentlyFavorite: Boolean)
}