package com.example.leboncointestapp.domain

import com.example.leboncointestapp.data.SongsListRepository

class SyncSongsListUseCase(
    private val songsListRepository: SongsListRepository,
) {
    suspend fun execute(): Result<Unit> =
        songsListRepository.syncSongsList()
}