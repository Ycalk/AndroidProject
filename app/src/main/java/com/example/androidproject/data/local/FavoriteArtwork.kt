package com.example.androidproject.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteArtwork(
    @PrimaryKey val objectID: Int,
    val title: String?,
    val artistDisplayName: String?,
    val primaryImageSmall: String?
)