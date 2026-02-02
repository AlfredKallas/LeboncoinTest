package com.example.leboncointestapp.presentation.error

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.leboncointestapp.R
import com.example.leboncointestapp.presentation.tests.tags.errorscreen.ErrorScreenSelectors

@Composable
fun ErrorScreen(
    title: String = stringResource(R .string.Error_Screen_Retry_Btn_Title),
    message: String,
    onRetry: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .testTag(ErrorScreenSelectors.ErrorScreenTag)
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            modifier = Modifier.testTag(ErrorScreenSelectors.ErrorScreenTextTag),
            text = "Error: $message"
        )
        Button(
            modifier = Modifier.testTag(ErrorScreenSelectors.ErrorScreenRetryBtn),
            onClick = onRetry
        ){
            Text(title)
        }
    }
}