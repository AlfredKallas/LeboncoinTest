package com.example.leboncointestapp.presentation.accounts

import com.example.leboncointestapp.domain.GetBanksListUseCase
import com.example.leboncointestapp.presentation.accounts.mappers.BanksListScreenMapper
import com.example.leboncointestapp.utils.StringProvider
import kotlinx.coroutines.CoroutineScope

interface AccountsPresenterFactory {
    fun create(coroutineScope: CoroutineScope): AccountsPresenter
}

class AccountsPresenterFactoryImpl(
    private val getBanksListUseCase: GetBanksListUseCase,
    private val banksListScreenMapper: BanksListScreenMapper,
    private val stringProvider: StringProvider
) : AccountsPresenterFactory {
    override fun create(coroutineScope: CoroutineScope): AccountsPresenter =
        AccountsPresenterImpl(
            coroutineScope = coroutineScope,
            getBanksListUseCase = getBanksListUseCase,
            banksListScreenMapper = banksListScreenMapper,
            stringProvider = stringProvider
        )
}