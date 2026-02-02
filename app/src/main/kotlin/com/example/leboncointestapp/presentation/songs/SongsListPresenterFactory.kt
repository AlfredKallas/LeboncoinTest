package com.example.leboncointestapp.presentation.songs

import com.example.leboncointestapp.domain.GetSongsListUseCasePaged
import com.example.leboncointestapp.presentation.songs.mappers.SongUiModelMapper
import kotlinx.coroutines.CoroutineScope

interface SongsListPresenterFactory {
    fun create(coroutineScope: CoroutineScope): SongsListPresenter
}

class SongsListPresenterFactoryImpl(
    private val getSongsListUseCasePaged: GetSongsListUseCasePaged,
    private val songUiModelMapper: SongUiModelMapper
) : SongsListPresenterFactory {
    override fun create(coroutineScope: CoroutineScope): SongsListPresenter =
        SongsListPresenterImpl(
            coroutineScope = coroutineScope,
            getSongsListUseCasePaged = getSongsListUseCasePaged,
            songUiModelMapper =  songUiModelMapper
        )
}