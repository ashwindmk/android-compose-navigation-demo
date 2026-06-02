package com.ashwin.android.composenavigation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ashwin.android.composenavigation.ui.theme.ComposeNavigationTheme

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(text = "Settings")
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsPreview() {
    ComposeNavigationTheme {
        SettingsScreen(modifier = Modifier.fillMaxSize())
    }
}
