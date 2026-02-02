package com.example.leboncointestapp.data

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.leboncointestapp.core.local.room.AlbumsDatabase
import com.example.leboncointestapp.core.local.room.models.AlbumWithSongsEntity
import com.example.leboncointestapp.core.network.NetworkClient
import com.example.leboncointestapp.data.mapper.AlbumWithSongsDatabaseMapper
import com.example.leboncointestapp.data.serviceType.AlbumsSongsServiceType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow

interface SongsListRepository {
    fun getAlbumsSongsListPaged(): Flow<PagingData<AlbumWithSongsEntity>>

    suspend fun syncSongsList(): Result<Unit>
}

class SongsListRepositoryImpl(
    private val networkClient: NetworkClient,
    private val database: AlbumsDatabase,
    private val albumWithSongsDatabaseMapper: AlbumWithSongsDatabaseMapper
): SongsListRepository {

    @OptIn(ExperimentalCoroutinesApi::class, ExperimentalPagingApi::class)
    override fun getAlbumsSongsListPaged(): Flow<PagingData<AlbumWithSongsEntity>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10, // DB page size (how many rows to read from DB at a time)
                prefetchDistance = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { database.albumsWithSongsDao().getAlbumsWithSongsPaged() }
        ).flow
    }

    override suspend fun syncSongsList(): Result<Unit> {
        // 1. Fetch data from API
        // Note: No page number logic needed since API is non-paginated
        return try {
            val response =
                networkClient.performSuspendedNetworkCall(AlbumsSongsServiceType()) // Returns List<UserDTO>

            if (response.isSuccess) {
                // 2. Store in Database within a Transaction
                val apiModels = response.getOrNull()

                val entities = apiModels?.let { models ->
                    albumWithSongsDatabaseMapper.toDatabaseModelList(models)
                }


                entities?.let { database.albumsWithSongsDao().clearAndInsertAlbumsWithSongs(it) }
            }
            Result.success(Unit)
        } catch (ex: Exception) {

            if (ex is CancellationException) throw ex
            Result.failure(ex)
        }
    }
}

