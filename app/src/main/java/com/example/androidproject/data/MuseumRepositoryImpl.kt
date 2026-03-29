package com.example.androidproject.data

import com.example.androidproject.data.network.MetApiService
import com.example.androidproject.domain.MuseumRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class MuseumRepositoryImpl(private val apiService: MetApiService) : MuseumRepository {

    override suspend fun getTopArtworks(query: String): List<MetObject> {
        val searchResponse = apiService.searchArtworks(query = query, hasImages = true)
        val ids = searchResponse.objectIDs?.take(15) ?: emptyList()

        return coroutineScope {
            ids.map { id ->
                async {
                    try { apiService.getArtworkById(id) }
                    catch (e: Exception) { null }
                }
            }.awaitAll().filterNotNull()
        }
    }

    override suspend fun getArtworkDetails(id: Int): MetObject {
        return apiService.getArtworkById(id)
    }
}