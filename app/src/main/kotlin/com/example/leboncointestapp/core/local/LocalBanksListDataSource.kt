package com.example.leboncointestapp.core.local

import com.example.leboncointestapp.core.LeboncoinTestException
import com.example.leboncointestapp.data.models.BankModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface LocalBanksListDataSource {
    fun getBanksList(): Flow<Result<List<BankModel>>>
    fun saveBanksList(banksList: List<BankModel>)
}

class LocalBanksListDataSourceImpl : LocalBanksListDataSource {
    private var localBanksList :List<BankModel> = emptyList()
    override fun getBanksList(): Flow<Result<List<BankModel>>> {
        return flow {
            if (localBanksList.isNotEmpty()) {
                emit(Result.success(localBanksList))
            } else {
                val exception =
                    LeboncoinTestException.NoLocalStorageException("No local data found")
                emit(Result.failure(exception))
            }
        }
    }

    override fun saveBanksList(banksList: List<BankModel>) {
        this.localBanksList = banksList
    }
}