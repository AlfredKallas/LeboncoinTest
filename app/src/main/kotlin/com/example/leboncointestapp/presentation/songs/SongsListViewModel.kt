package com.example.leboncointestapp.presentation.songs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.leboncointestapp.domain.SyncSongsListUseCase
import com.example.leboncointestapp.utils.Event
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SongsListViewModel(
    songsListPresenterFactory: SongsListPresenterFactory,
    private val syncSongsListUseCase: SyncSongsListUseCase
): ViewModel() {

    init {
        viewModelScope.launch {
            try {
                syncSongsListUseCase.execute()
            } catch (e: Exception) {
                // Handle network errors (show snackbar, etc.)
            }
        }
    }

    private val songsListPresenter = songsListPresenterFactory.create(viewModelScope)

//    val uiState = operationsListPresenter.uiState.onStart {
//        getAccountOperationsList()
//    }.stateInWhileSubscribed(
//        initialValue = SongsListUIState.Loading
//    )

    val paginationFlow = songsListPresenter.paginationFlow
        .cachedIn(viewModelScope)

    val events: StateFlow<Event<SongsListEvents>?> = songsListPresenter.events

//    fun getAccountOperationsList(){
//        viewModelScope.launch {
//            operationsListPresenter.getSongsList(navArgs.accountId)
//        }
//    }
}