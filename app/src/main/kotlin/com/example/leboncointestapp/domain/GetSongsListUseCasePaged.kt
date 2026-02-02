package com.example.leboncointestapp.domain

import androidx.paging.PagingData
import androidx.paging.map
import com.example.leboncointestapp.core.local.room.models.AlbumWithSongsEntity
import com.example.leboncointestapp.data.SongsListRepository
import com.example.leboncointestapp.domain.mappers.SongMapper
import com.example.leboncointestapp.domain.models.Song
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetSongsListUseCasePaged(
    private val songsListRepository: SongsListRepository,
    private val songMapper: SongMapper
) {
    fun execute(): Flow<PagingData<Song>> =
        songsListRepository.getAlbumsSongsListPaged()
            .map { value: PagingData<AlbumWithSongsEntity> ->
                value.map {
                    songMapper.toAlbumWithSong(it)
                }
            }
}