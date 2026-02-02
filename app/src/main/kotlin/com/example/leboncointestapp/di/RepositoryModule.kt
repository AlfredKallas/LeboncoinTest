package com.example.leboncointestapp.di

import com.example.leboncointestapp.data.AlbumsAndSongsRemoteMediator
import com.example.leboncointestapp.data.BanksListRepository
import com.example.leboncointestapp.data.BanksListRepositoryImpl
import com.example.leboncointestapp.data.SongsListRepository
import com.example.leboncointestapp.data.SongsListRepositoryImpl
import com.example.leboncointestapp.data.mapper.AlbumWithSongsDatabaseMapper
import com.example.leboncointestapp.data.mapper.AlbumWithSongsDatabaseMapperImpl
import org.koin.dsl.module

val repositoryModule = module {
    single<BanksListRepository> {
        BanksListRepositoryImpl(get(), get())
    }

    factory<AlbumWithSongsDatabaseMapper> {
        AlbumWithSongsDatabaseMapperImpl()
    }

    single {
        AlbumsAndSongsRemoteMediator(
            api = get(),
            database = get(),
            albumWithSongsDatabaseMapper = get()
        )
    }

    single<SongsListRepository> {
        SongsListRepositoryImpl(
            get(),
            get(),
            get()
        )
    }
}