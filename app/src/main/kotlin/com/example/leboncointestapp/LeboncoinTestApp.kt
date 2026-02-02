package com.example.leboncointestapp

import android.app.Application
import com.example.leboncointestapp.core.network.AppConfig
import com.example.leboncointestapp.di.initKoin

class LeboncoinTestApp: Application() {
    override fun onCreate() {
        super.onCreate()
        val appConfig = AppConfig(
            isDebug = BuildConfig.DEBUG,
            baseUrl = BuildConfig.BASE_URL
        )
        initKoin(this, appConfig)
    }
}