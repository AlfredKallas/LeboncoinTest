package com.example.leboncointestapp.core.local.room.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class AlbumWithSongsEntity(
    val albumId: Long,
    @PrimaryKey
    val id: Long,
    val title: String,
    val url: String,
    val thumbnailUrl: String,
)
