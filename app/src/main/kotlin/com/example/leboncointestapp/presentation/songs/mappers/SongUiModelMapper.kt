package com.example.leboncointestapp.presentation.songs.mappers

import com.example.leboncointestapp.domain.models.Song
import com.example.leboncointestapp.presentation.songs.SongsListActions
import com.example.leboncointestapp.presentation.songs.models.SongUIModel

interface SongUiModelMapper {
    fun toUIModel(song: Song, actions: SongsListActions): SongUIModel

    fun toUIModelList(songs: List<Song>, actions: SongsListActions): List<SongUIModel>
}

class SongUiModelMapperImpl : SongUiModelMapper {
    override fun toUIModel(song: Song, actions: SongsListActions): SongUIModel =
        SongUIModel(
            id = song.id.toString(),
            title = song.title,
            thumbnailUrl = song.thumbnailUrl,
            onSongClicked = { actions.onSongClicked(song.id) }
        )

    override fun toUIModelList(songs: List<Song>, actions: SongsListActions): List<SongUIModel> =
        songs.map { toUIModel(it, actions) }

}