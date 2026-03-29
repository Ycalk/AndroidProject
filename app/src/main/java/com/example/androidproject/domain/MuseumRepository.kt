package com.example.androidproject.domain

import com.example.androidproject.data.MetObject

interface MuseumRepository {
    suspend fun getTopArtworks(query: String): List<MetObject>
    suspend fun getArtworkDetails(id: Int): MetObject
}