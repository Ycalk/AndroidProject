package com.example.androidproject.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FavoriteArtwork::class], version = 1, exportSchema = false)
abstract class MuseumDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile
        private var INSTANCE: MuseumDatabase? = null

        fun getDatabase(context: Context): MuseumDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MuseumDatabase::class.java,
                    "museum_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}