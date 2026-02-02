package com.example.leboncointestapp.data

import com.example.leboncointestapp.core.local.LocalBanksListDataSource
import com.example.leboncointestapp.core.network.NetworkClient
import com.example.leboncointestapp.data.models.BankModel
import com.example.leboncointestapp.data.serviceType.BankAccountsService
import com.example.leboncointestapp.utils.onSuccess
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf

interface BanksListRepository {
    fun getBanksList(): Flow<Result<List<BankModel>>>
}

class BanksListRepositoryImpl(
    private val networkClient: NetworkClient,
    private val localBanksListDataSource: LocalBanksListDataSource
): BanksListRepository {
    @OptIn(ExperimentalCoroutinesApi::class)
    override fun getBanksList(): Flow<Result<List<BankModel>>> {
        return localBanksListDataSource.getBanksList().flatMapLatest { result ->
            if (result.isSuccess) {
                flowOf(result)
            } else {
                networkClient.performNetworkCall(BankAccountsService()).onSuccess {
                    localBanksListDataSource.saveBanksList(it)
                }
            }
        }
    }
}