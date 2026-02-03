package com.example.leboncointestapp.presentation.songs

import androidx.paging.PagingData
import androidx.paging.map
import com.example.leboncointestapp.domain.GetSongsListUseCasePaged
import com.example.leboncointestapp.presentation.songs.mappers.SongUiModelMapper
import com.example.leboncointestapp.presentation.songs.models.SongUIModel
import com.example.leboncointestapp.utils.Event
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

//sealed class SongsListUIState() {
//    object Loading : SongsListUIState()
//    data class Success(val songsList: List<SongUIModel>) : SongsListUIState()
//    data class Error(val message: String, val onRetry: () -> Unit = {}) : SongsListUIState()
//}

interface SongsListActions {
    fun onSongClicked(songId: Long)
}


sealed class SongsListEvents {
    data class OnSongClicked(val songId: Long) : SongsListEvents()
}

interface SongsListPresenter {
//    val uiState: Flow<SongsListUIState>
    val paginationFlow: Flow<PagingData<SongUIModel>>

    val events: StateFlow<Event<SongsListEvents>?>
}

class SongsListPresenterImpl(
    private val coroutineScope: CoroutineScope,
    getSongsListUseCasePaged: GetSongsListUseCasePaged,
    private val songUiModelMapper: SongUiModelMapper
) : SongsListPresenter, SongsListActions {


//    private val _uiState = MutableStateFlow<SongsListUIState>(SongsListUIState.Loading)
//    override val uiState: StateFlow<SongsListUIState> = _uiState

    override val paginationFlow: Flow<PagingData<SongUIModel>> = getSongsListUseCasePaged.execute().map { value ->
        value.map {
            songUiModelMapper.toUIModel(it, this)
        }
    }

    private val _events = MutableStateFlow<Event<SongsListEvents>?>(null)
    override val events: StateFlow<Event<SongsListEvents>?> = _events.asStateFlow()

    override fun onSongClicked(songId: Long) {
        _events.update {  Event(SongsListEvents.OnSongClicked(songId)) }
    }
}