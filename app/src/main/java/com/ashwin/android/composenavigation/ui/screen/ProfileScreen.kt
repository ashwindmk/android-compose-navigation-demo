package com.ashwin.android.composenavigation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ashwin.android.composenavigation.ui.theme.ComposeNavigationTheme

@Composable
fun ProfileScreen(
    username: String,
    fullName: String,
    gender: String,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(top = 24.dp)
    ) {
        val textModifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 16.dp, start = 48.dp, end = 48.dp)
        Text(text = "Username : $username", modifier = textModifier)
        Text(text = "Full Name : $fullName", modifier = textModifier)
        Text(text = "Gender : $gender", modifier = textModifier)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    ComposeNavigationTheme {
        ProfileScreen(
            username = "johnd01",
            fullName = "John Doe",
            gender = "Male",
            modifier = Modifier.fillMaxSize()
        )
    }
}
