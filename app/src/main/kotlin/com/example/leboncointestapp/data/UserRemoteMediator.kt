package com.example.leboncointestapp.data

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.example.leboncointestapp.core.LeboncoinTestException
import com.example.leboncointestapp.core.local.room.AlbumsDatabase
import com.example.leboncointestapp.core.local.room.models.AlbumWithSongsEntity
import com.example.leboncointestapp.core.network.NetworkClient
import com.example.leboncointestapp.data.mapper.AlbumWithSongsDatabaseMapper
import com.example.leboncointestapp.data.serviceType.AlbumsSongsServiceType

@OptIn(ExperimentalPagingApi::class)
class AlbumsAndSongsRemoteMediator(
    private val api: NetworkClient,
    private val database: AlbumsDatabase,
    private val albumWithSongsDatabaseMapper: AlbumWithSongsDatabaseMapper
) : RemoteMediator<Int, AlbumWithSongsEntity>() {
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, AlbumWithSongsEntity>
    ): MediatorResult {
        // Determine if we need to fetch data
        return when (loadType) {
                LoadType.REFRESH -> {
                    // 1. Fetch data from API
                    // Note: No page number logic needed since API is non-paginated
                    val response = api.performSuspendedNetworkCall(AlbumsSongsServiceType()) // Returns List<UserDTO>

                    if (response.isSuccess) {
                        // 2. Store in Database within a Transaction
                        val apiModels = response.getOrNull()

                        val entities = apiModels?.let { models -> albumWithSongsDatabaseMapper.toDatabaseModelList(models) }


                        entities?.let { database.albumsWithSongsDao().clearAndInsertAlbumsWithSongs(it) }

                        // 3. Signal Success
                        // endOfPaginationReached = true because we fetched EVERYTHING.
                        MediatorResult.Success(endOfPaginationReached = true)
                    } else {
                        // 4. Signal Error
                        MediatorResult.Error(response.exceptionOrNull() as? LeboncoinTestException ?: LeboncoinTestException.UnknownErrorException("Unknown Error"))
                    }
                }
                LoadType.PREPEND, LoadType.APPEND -> {
                    // No need to fetch anything for prepending since we have the full list

                    // Since the API sends the full list at once (Refresh),
                    // there is no "Page 2" to append.
                    // We declare endOfPaginationReached = true immediately.
                    return MediatorResult.Success(endOfPaginationReached = true)
                }
            }
    }
}