package com.example.leboncointestapp.utils

import android.content.Context
import androidx.annotation.StringRes

interface StringProvider {
    suspend fun getString(
        @StringRes resource: Int
    ): String
}

class StringProviderImpl(
    private val context: Context
): StringProvider {
    override suspend fun getString(resource: Int): String {
        return context.getString(resource)
    }
}
