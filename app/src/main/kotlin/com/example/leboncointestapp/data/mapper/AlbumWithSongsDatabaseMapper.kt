package com.example.leboncointestapp.data.mapper

import com.example.leboncointestapp.core.local.room.models.AlbumWithSongsEntity
import com.example.leboncointestapp.data.models.AlbumModel

interface AlbumWithSongsDatabaseMapper {
    fun toDatabaseModelList(albumModels: List<AlbumModel>): List<AlbumWithSongsEntity>

    fun toDatabaseModel(albumModel: AlbumModel): AlbumWithSongsEntity

}

class AlbumWithSongsDatabaseMapperImpl: AlbumWithSongsDatabaseMapper {
    override fun toDatabaseModelList(albumModels: List<AlbumModel>): List<AlbumWithSongsEntity> {
        if (albumModels.isEmpty()) {
            return emptyList()
        }
        return albumModels.map { toDatabaseModel(it) }
    }

    override fun toDatabaseModel(albumModel: AlbumModel): AlbumWithSongsEntity =
        AlbumWithSongsEntity(
            albumId = albumModel.albumId,
            id = albumModel.id,
            title = albumModel.title,
            url = albumModel.url,
            thumbnailUrl = albumModel.thumbnailUrl
        )
}