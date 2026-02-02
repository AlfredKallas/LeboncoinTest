package com.example.leboncointestapp.di

import com.example.leboncointestapp.domain.di.domainModule
import com.example.leboncointestapp.presentation.accounts.di.accountsScreenModule
import com.example.leboncointestapp.presentation.operations.di.accountOperationsScreenModule
import com.example.leboncointestapp.core.network.AppConfig
import com.example.leboncointestapp.presentation.songs.di.SongsScreenModule

fun appModule(appConfig: AppConfig) =
    listOf(
        networkModule(appConfig = appConfig),
        localStorageModule,
        dateTimeModule,
        utilsModule,
        repositoryModule,
        domainModule,
        SongsScreenModule,
        accountsScreenModule,
        accountOperationsScreenModule
    )