package com.ashwin.android.composenavigation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ashwin.android.composenavigation.ui.theme.ComposeNavigationTheme

@Composable
fun HomeScreen(
    onSettingsClick: () -> Unit,
    onProfileClick: (String, String, String) -> Unit,
    modifier: Modifier
) {
    val username = "johnd01"
    val fullName = "John Doe"
    val gender = "male"

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(48.dp)
    ) {
        Button(
            onClick = onSettingsClick,
            modifier = Modifier.width(124.dp).padding(top = 16.dp, bottom = 16.dp)
        ) {
            Text(text = "Settings")
        }

        Button(
            onClick = {
                onProfileClick(username, fullName, gender)
            },
            modifier = Modifier.width(124.dp).padding(top = 16.dp, bottom = 16.dp)
        ) {
            Text(text = "Profile")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomePreview() {
    ComposeNavigationTheme {
        HomeScreen(
            onSettingsClick = {},
            onProfileClick = { _, _, _ -> },
            modifier = Modifier.fillMaxSize()
        )
    }
}
