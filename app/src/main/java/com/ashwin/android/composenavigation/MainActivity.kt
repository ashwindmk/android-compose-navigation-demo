package com.ashwin.android.composenavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ashwin.android.composenavigation.ui.navigation.NavGraph
import com.ashwin.android.composenavigation.ui.theme.ComposeNavigationTheme
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hasRoute
import com.ashwin.android.composenavigation.ui.navigation.HomeDestination
import com.ashwin.android.composenavigation.ui.navigation.ProfileDestination
import com.ashwin.android.composenavigation.ui.navigation.SettingsDestination

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeNavigationTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val canNavigateBack = navController.previousBackStackEntry != null

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val topBarTitle = when {
        navBackStackEntry?.destination?.hasRoute<HomeDestination>() == true -> "Home"
        navBackStackEntry?.destination?.hasRoute<SettingsDestination>() == true -> "Settings"
        navBackStackEntry?.destination?.hasRoute<ProfileDestination>() == true -> "Profile"
        else -> "Compose Navigation Demo"
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = topBarTitle)
                },
                navigationIcon = {
                    if (canNavigateBack) {
                        IconButton(
                            onClick = {
                                navController.navigateUp()
                            }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.baseline_arrow_back_ios_24),
                                contentDescription = "Back"
                            )
                        }
                    }
                }
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavGraph(
            navController = navController,
            modifier = modifier.padding(innerPadding)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreenPreview() {
    ComposeNavigationTheme {
        MainScreen()
    }
}
