package com.example.leboncointestapp.domain.di

import com.example.leboncointestapp.domain.GetAccountOperationsListUseCase
import com.example.leboncointestapp.domain.GetBanksListUseCase
import com.example.leboncointestapp.domain.GetSongsListUseCasePaged
import com.example.leboncointestapp.domain.SyncSongsListUseCase
import com.example.leboncointestapp.domain.mappers.AccountMapper
import com.example.leboncointestapp.domain.mappers.AccountMapperImpl
import com.example.leboncointestapp.domain.mappers.BankMapper
import com.example.leboncointestapp.domain.mappers.BankMapperImpl
import com.example.leboncointestapp.domain.mappers.OperationMapper
import com.example.leboncointestapp.domain.mappers.OperationMapperImpl
import com.example.leboncointestapp.domain.mappers.SongMapper
import com.example.leboncointestapp.domain.mappers.SongMapperImpl
import org.koin.dsl.module

val domainModule = module {

    factory<OperationMapper> {
        OperationMapperImpl(get())
    }

    factory<AccountMapper> {
        AccountMapperImpl(get())
    }

    factory<BankMapper> {
        BankMapperImpl(get())
    }

    factory<SongMapper> {
        SongMapperImpl()
    }

    factory {
        GetSongsListUseCasePaged(
            songsListRepository = get(),
            songMapper = get()
        )
    }

    factory {
        SyncSongsListUseCase(
            songsListRepository = get()
        )
    }

    factory {
        GetBanksListUseCase(
            banksListRepository = get(),
            bankMapper = get()
        )
    }

    factory {
        GetAccountOperationsListUseCase(
            accountsRepository = get(),
            accountMapper = get()
        )
    }
}