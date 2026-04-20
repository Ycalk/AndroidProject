package com.example.androidproject.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): Flow<List<FavoriteArtwork>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE objectID = :id)")
    fun isFavorite(id: Int): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(artwork: FavoriteArtwork): Long

    @Delete
    suspend fun deleteFavorite(artwork: FavoriteArtwork): Int
}