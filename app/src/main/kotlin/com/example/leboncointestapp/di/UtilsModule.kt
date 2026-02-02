package com.example.leboncointestapp.di

import com.example.leboncointestapp.utils.StringProvider
import com.example.leboncointestapp.utils.StringProviderImpl
import com.example.leboncointestapp.utils.currencyformatter.CurrencyFormatter
import com.example.leboncointestapp.utils.currencyformatter.CurrencyFormatterImpl
import org.koin.dsl.module

val utilsModule = module {
    single<CurrencyFormatter> {
        CurrencyFormatterImpl()
    }
    single<StringProvider> {
        StringProviderImpl(get())
    }
}