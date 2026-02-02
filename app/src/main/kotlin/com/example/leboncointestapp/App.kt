package com.example.leboncointestapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

import com.example.leboncointestapp.presentation.navigation.MainAppNavHost
import com.example.leboncointestapp.ui.theme.LeboncoinTestAppTheme

@Composable
@Preview
fun App() {
    LeboncoinTestAppTheme {
        MainAppNavHost()
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}