package com.example.leboncointestapp.presentation.songs

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardBackspace
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.leboncointestapp.R
import com.example.leboncointestapp.presentation.error.ErrorScreen
import com.example.leboncointestapp.presentation.songs.models.SongUIModel
import com.example.leboncointestapp.presentation.tests.tags.operationslistscreen.AccountOperationsListScreenSelectors
import com.example.leboncointestapp.ui.theme.LeboncoinTestAppTheme
import com.example.leboncointestapp.utils.ConsumeOneTimeEvents
import com.example.leboncointestapp.utils.pagingdsl.HandlePagingItems
import com.example.leboncointestapp.utils.pagingdsl.StablePagingItems
import com.example.leboncointestapp.utils.shimmer
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SongsListScreen(
    modifier: Modifier = Modifier,
    onSongClicked: (songId: String) -> Unit = {},
    onBackNavigation: () -> Unit = {}
) {
    val viewModel = koinViewModel<SongsListViewModel>()
    val pagingItems = viewModel.paginationFlow.collectAsLazyPagingItems()

    val stableItems = remember(pagingItems) { StablePagingItems(pagingItems) }

    viewModel.events.ConsumeOneTimeEvents {
        when(it) {
            is SongsListEvents.OnSongClicked -> onSongClicked.invoke(it.songId.toString())
        }
    }

    SongsListScreen(modifier, stableItems,
        onBackNavigation = onBackNavigation
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun SongsListScreen(
    modifier: Modifier = Modifier,
    pagingItems: StablePagingItems<SongUIModel>,
    onBackNavigation: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(
                        modifier = Modifier
                            .testTag(
                                AccountOperationsListScreenSelectors
                                    .AccountOperationsListBackNavigationTag
                            ),
                        onClick = onBackNavigation
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardBackspace,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.padding(paddingValues)
        ) {
            val dpCacheWindow = LazyLayoutCacheWindow(ahead = 150.dp, behind = 150.dp)

            val songsListState = rememberLazyListState(
                cacheWindow = dpCacheWindow
            )

            HandlePagingItems(pagingItems) {
                onRefresh { SongsLoadingScreen() }
                onError { error ->
                    ErrorScreen(
                        message = error.message.orEmpty(),
                        onRetry = { pagingItems.items.retry() }
                    )
                }
                onSuccess { _ ->
                    LazyColumn(
                        state = songsListState,
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        onPagingItems(key = { it.id }) { index, song ->
                            SongCard(
                                modifier = Modifier.testTag(AccountOperationsListScreenSelectors.OperationCardTag(index)),
                                song = song,
                                operationIndex = index
                            )
                        }
                        onAppendItem { CircularProgressIndicator(Modifier.padding(6.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun SongsListStatelessContent(
    songs: List<SongUIModel>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = songs,
            key = { it.id }
        ) { song ->
            SongCard(
                song = song,
                operationIndex = songs.indexOf(song)
            )
        }
    }
}

@Composable
fun SongCard(
    modifier: Modifier = Modifier,
    song: SongUIModel,
    operationIndex: Int
) {
    Card (
        modifier = modifier.clickable(true){
            song.onSongClicked()
        }
    ) {
        Row(
            Modifier.fillMaxWidth()
                .padding(horizontal = 32.dp)
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            var loading by remember { mutableStateOf(true) }
            // 2. Image (Foreground)
            AsyncImage(
                modifier = Modifier
                    .size(150.pxToDp())
                    .clip(RoundedCornerShape(12.dp))
                    .shimmer(loading),
                onSuccess = {
                    loading = false
                },
                onError = {
                    println("The image was not loaded because of: ${it.result.throwable.message}")
                    loading = false
                },
                error = painterResource(R.drawable.placeholder_image),
                model = ImageRequest.Builder(LocalContext.current)
                    .data(song.thumbnailUrl)
                    .crossfade(true)
                    .diskCachePolicy(CachePolicy.ENABLED)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                modifier = Modifier
                    .testTag(AccountOperationsListScreenSelectors.OperationTitleTag(operationIndex)),
                text = song.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
            )
        }
    }
}

@Composable
fun Int.pxToDp() = with(LocalDensity.current) { this@pxToDp.toDp() }

@Composable
fun SongsLoadingScreen() {
    LazyColumn(
        userScrollEnabled = false,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(10) {
            PlaceHolderSongCard()
        }
    }
}

@Composable
fun PlaceHolderSongCard(
) {
    Card {
        Row(
            Modifier.fillMaxWidth()
                .padding(horizontal = 32.dp)
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier
                .size(150.pxToDp())
                .clip(RoundedCornerShape(12.dp))
                .shimmer(true)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .shimmer(true),
                text = "",
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@PreviewLightDark
@PreviewScreenSizes
@Composable
fun SongsListScreenPreview() {
    LeboncoinTestAppTheme {
        val songs = List(10) { index ->
            SongUIModel(
                id = index.toString(),
                title = "Song title $index",
                thumbnailUrl = "https://via.placeholder.com/150",
                onSongClicked = {}
            )
        }
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { },
                    navigationIcon = {
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardBackspace,
                                contentDescription = null
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            SongsListStatelessContent(
                songs = songs,
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun SongCardPreview() {
    LeboncoinTestAppTheme {
        SongCard(
            song = SongUIModel(
                id = "1",
                title = "Song title 1",
                thumbnailUrl = "https://via.placeholder.com/150",
                onSongClicked = {}
            ),
            operationIndex = 0
        )
    }
}

@PreviewLightDark
@PreviewScreenSizes
@Composable
private fun SongsLoadingScreenPreview() {
    LeboncoinTestAppTheme {
        SongsLoadingScreen()
    }
}

@PreviewLightDark
@Composable
private fun PlaceHolderSongCardPreview() {
    LeboncoinTestAppTheme {
        PlaceHolderSongCard()
    }
}
