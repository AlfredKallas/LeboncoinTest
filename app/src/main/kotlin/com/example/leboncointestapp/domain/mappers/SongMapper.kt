package com.example.leboncointestapp.domain.mappers

import com.example.leboncointestapp.core.local.room.models.AlbumWithSongsEntity
import com.example.leboncointestapp.domain.models.Song

interface SongMapper {
    fun toAlbumWithSong(albumWithSongsEntity: AlbumWithSongsEntity): Song

    fun toAlbumWithSongsList(albumWithSongsEntityList: List<AlbumWithSongsEntity>): List<Song>
}

class SongMapperImpl : SongMapper {
    override fun toAlbumWithSong(albumWithSongsEntity: AlbumWithSongsEntity): Song =
        Song(
            id = albumWithSongsEntity.id,
            title = albumWithSongsEntity.title,
            url = albumWithSongsEntity.url,
            thumbnailUrl = albumWithSongsEntity.thumbnailUrl
        )

    override fun toAlbumWithSongsList(albumWithSongsEntityList: List<AlbumWithSongsEntity>): List<Song> =
        albumWithSongsEntityList.map { toAlbumWithSong(it) }

}