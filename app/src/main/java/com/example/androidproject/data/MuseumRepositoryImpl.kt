package com.example.androidproject.data

import com.example.androidproject.data.local.FavoriteArtwork
import com.example.androidproject.data.local.FavoriteDao
import com.example.androidproject.data.network.MetApiService
import com.example.androidproject.domain.MuseumRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class MuseumRepositoryImpl(
    private val apiService: MetApiService,
    private val favoriteDao: FavoriteDao
) : MuseumRepository {

    override suspend fun getTopArtworks(query: String, hasImages: Boolean): List<MetObject> {
        val searchResponse = apiService.searchArtworks(query = query, hasImages = hasImages)
        val ids = searchResponse.objectIDs?.take(15) ?: emptyList()

        return coroutineScope {
            ids.map { id ->
                async {
                    try { apiService.getArtworkById(id) }
                    catch (_: Exception) { null }
                }
            }.awaitAll().filterNotNull()
        }
    }

    override suspend fun getArtworkDetails(id: Int): MetObject {
        return apiService.getArtworkById(id)
    }

    override fun getFavorites() = favoriteDao.getAllFavorites()

    override fun isFavorite(id: Int) = favoriteDao.isFavorite(id)

    override suspend fun toggleFavorite(artwork: MetObject, isCurrentlyFavorite: Boolean) {
        val fav = FavoriteArtwork(
            artwork.objectID,
            artwork.title,
            artwork.artistDisplayName,
            artwork.primaryImageSmall
        )
        if (isCurrentlyFavorite) favoriteDao.deleteFavorite(fav)
        else favoriteDao.insertFavorite(fav)
    }
}