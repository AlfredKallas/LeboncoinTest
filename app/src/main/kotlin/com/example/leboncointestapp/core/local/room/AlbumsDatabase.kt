package com.example.leboncointestapp.core.local.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.leboncointestapp.core.local.room.models.AlbumWithSongsEntity

@Database(
    entities =
        [
            AlbumWithSongsEntity::class
        ],
    version = 1,
    exportSchema = false
)
abstract class AlbumsDatabase : RoomDatabase() {
    abstract fun albumsWithSongsDao(): AlbumsWithSongsDao
    companion object {
        @Volatile
        private var INSTANCE: AlbumsDatabase? = null
        fun getDatabase(context: Context): AlbumsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AlbumsDatabase::class.java,
                    "albums_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}