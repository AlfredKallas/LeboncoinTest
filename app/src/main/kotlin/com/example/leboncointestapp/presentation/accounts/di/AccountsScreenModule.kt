package com.example.leboncointestapp.presentation.accounts.di

import com.example.leboncointestapp.presentation.accounts.AccountsPresenterFactory
import com.example.leboncointestapp.presentation.accounts.AccountsPresenterFactoryImpl
import com.example.leboncointestapp.presentation.accounts.AccountsViewModel
import com.example.leboncointestapp.presentation.accounts.mappers.AccountsUIModelMapper
import com.example.leboncointestapp.presentation.accounts.mappers.AccountsUIModelMapperImpl
import com.example.leboncointestapp.presentation.accounts.mappers.BankSectionMapper
import com.example.leboncointestapp.presentation.accounts.mappers.BankSectionMapperImpl
import com.example.leboncointestapp.presentation.accounts.mappers.BankUIModelMapper
import com.example.leboncointestapp.presentation.accounts.mappers.BankUIModelMapperImpl
import com.example.leboncointestapp.presentation.accounts.mappers.BanksListScreenMapper
import com.example.leboncointestapp.presentation.accounts.mappers.BanksListScreenMapperImpl
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val accountsScreenModule = module {

    factory<AccountsUIModelMapper> {
        AccountsUIModelMapperImpl(get())
    }

    factory<BankUIModelMapper> {
        BankUIModelMapperImpl(get(), get())
    }

    factory<BankSectionMapper> {
        BankSectionMapperImpl(get())
    }

    factory<BanksListScreenMapper> {
        BanksListScreenMapperImpl(get(), get())
    }

    factory<AccountsPresenterFactory> {
        AccountsPresenterFactoryImpl(get(), get(), get())
    }

    viewModelOf(::AccountsViewModel)
}