package com.example.leboncointestapp.core.local.room

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.leboncointestapp.core.local.room.models.AlbumWithSongsEntity

@Dao
interface AlbumsWithSongsDao {

    @Query("SELECT Count(*) FROM albumWithSongsEntity")
    suspend fun getAlbumsWithSongs(): Int

    @Query("SELECT * FROM albumWithSongsEntity")
    fun getAlbumsWithSongsPaged(): PagingSource<Int, AlbumWithSongsEntity>

    @Query("DELETE FROM albumwithsongsentity")
    suspend fun clearAll()

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlbumsWithSongs(albumsWithSongs: List<AlbumWithSongsEntity>)

    // Transaction wrapper for atomic operations
    @Transaction
    suspend fun clearAndInsertAlbumsWithSongs(albumsWithSongs: List<AlbumWithSongsEntity>) {
        clearAll()
        insertAlbumsWithSongs(albumsWithSongs)
    }

}