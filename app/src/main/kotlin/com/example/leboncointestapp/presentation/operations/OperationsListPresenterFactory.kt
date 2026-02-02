package com.example.leboncointestapp.presentation.operations

import com.example.leboncointestapp.domain.GetAccountOperationsListUseCase
import com.example.leboncointestapp.presentation.operations.mappers.AccountOperationsScreenModelMapper
import kotlinx.coroutines.CoroutineScope

interface OperationsListPresenterFactory {
    fun create(coroutineScope: CoroutineScope): OperationsListPresenter
}

class OperationsListPresenterFactoryImpl(
    private val getAccountOperationsListUseCase: GetAccountOperationsListUseCase,
    private val accountOperationsScreenModelMapper: AccountOperationsScreenModelMapper
) : OperationsListPresenterFactory {
    override fun create(coroutineScope: CoroutineScope): OperationsListPresenter =
        OperationsListPresenterImpl(
            coroutineScope = coroutineScope,
            getAccountOperationsListUseCase = getAccountOperationsListUseCase,
            accountOperationsScreenModelMapper = accountOperationsScreenModelMapper
        )
}