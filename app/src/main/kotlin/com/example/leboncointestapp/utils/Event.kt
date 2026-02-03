package com.example.leboncointestapp.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.StateFlow
import kotlin.concurrent.atomics.AtomicBoolean
import kotlin.concurrent.atomics.ExperimentalAtomicApi

class Event<Data: Any>(
    private val data: Data
) {
    @OptIn(ExperimentalAtomicApi::class)
    private val handled = AtomicBoolean(false)

    @OptIn(ExperimentalAtomicApi::class)
    fun consumeIfNotHandled(): Data? {
        if (handled.compareAndSet(expectedValue = false, newValue = true)) {
            return this.data
        }
        return null
    }
}

@Composable
fun <T: Any> StateFlow<Event<T>?>.ConsumeOneTimeEvents(onEvent: (T) -> Unit) {
    val uiEvent by this.collectAsStateWithLifecycle()
    LaunchedEffect(uiEvent) {
        uiEvent?.consumeIfNotHandled()?.let { event ->
            onEvent(event)
        }
    }
}