package com.example.leboncointestapp.di

import com.example.leboncointestapp.utils.DateFormatter
import com.example.leboncointestapp.utils.DateFormatterImpl
import com.example.leboncointestapp.utils.DateTimeParser
import com.example.leboncointestapp.utils.DateTimeParserImpl
import kotlinx.datetime.TimeZone
import org.koin.dsl.module

val dateTimeModule = module {
    single {
        TimeZone.currentSystemDefault()
    }

    factory <DateFormatter> {
        DateFormatterImpl()
    }

    factory<DateTimeParser> {
        DateTimeParserImpl(get())
    }
}