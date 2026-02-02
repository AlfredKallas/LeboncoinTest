package com.example.leboncointestapp.presentation.songs.di

import com.example.leboncointestapp.presentation.songs.SongsListPresenterFactory
import com.example.leboncointestapp.presentation.songs.SongsListPresenterFactoryImpl
import com.example.leboncointestapp.presentation.songs.SongsListViewModel
import com.example.leboncointestapp.presentation.songs.mappers.SongUiModelMapper
import com.example.leboncointestapp.presentation.songs.mappers.SongUiModelMapperImpl
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val SongsScreenModule = module {

    factory<SongUiModelMapper> {
        SongUiModelMapperImpl()
    }

    factory<SongsListPresenterFactory> {
        SongsListPresenterFactoryImpl(get(), get())
    }

    viewModelOf(::SongsListViewModel)
}