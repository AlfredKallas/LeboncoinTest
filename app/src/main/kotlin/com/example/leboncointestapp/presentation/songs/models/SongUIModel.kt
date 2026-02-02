package com.example.leboncointestapp.presentation.songs.models

data class SongUIModel(
    val id: String,
    val title: String,
    val thumbnailUrl: String,
    val onSongClicked: () -> Unit
)