package com.example.leboncointestapp.di

import com.example.leboncointestapp.core.local.LocalBanksListDataSource
import com.example.leboncointestapp.core.local.LocalBanksListDataSourceImpl
import com.example.leboncointestapp.core.local.room.AlbumsDatabase
import org.koin.dsl.module

val localStorageModule = module {
    single<AlbumsDatabase> {
        AlbumsDatabase.getDatabase(get())
    }

    single<LocalBanksListDataSource> {
        LocalBanksListDataSourceImpl()
    }
}