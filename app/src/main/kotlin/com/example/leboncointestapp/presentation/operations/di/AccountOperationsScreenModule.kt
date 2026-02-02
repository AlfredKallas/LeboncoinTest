package com.example.leboncointestapp.presentation.operations.di

import com.example.leboncointestapp.presentation.operations.OperationsListPresenterFactory
import com.example.leboncointestapp.presentation.operations.OperationsListPresenterFactoryImpl
import com.example.leboncointestapp.presentation.operations.OperationsListViewModel
import com.example.leboncointestapp.presentation.operations.mappers.AccountOperationsScreenModelMapper
import com.example.leboncointestapp.presentation.operations.mappers.AccountOperationsScreenModelMapperImpl
import com.example.leboncointestapp.presentation.operations.mappers.OperationUiModelMapper
import com.example.leboncointestapp.presentation.operations.mappers.OperationUiModelMapperImpl
import com.example.leboncointestapp.utils.DefaultNavArgsProvider
import com.example.leboncointestapp.utils.NavArgsProvider
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val accountOperationsScreenModule = module {

    factory<OperationUiModelMapper> {
        OperationUiModelMapperImpl(
            dateFormatter = get(),
            currencyFormatter = get()
        )
    }

    factory<AccountOperationsScreenModelMapper> {
        AccountOperationsScreenModelMapperImpl(
            operationUiModelMapper = get(),
            currencyFormatter = get()
        )
    }

    factory<OperationsListPresenterFactory> {
        OperationsListPresenterFactoryImpl(get(), get())
    }

    viewModelOf(::OperationsListViewModel)
    factory<NavArgsProvider> {
        DefaultNavArgsProvider(get())
    }
}