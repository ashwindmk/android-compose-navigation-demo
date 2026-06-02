package com.ashwin.android.composenavigation.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.ashwin.android.composenavigation.ui.screen.HomeScreen
import com.ashwin.android.composenavigation.ui.screen.ProfileScreen
import com.ashwin.android.composenavigation.ui.screen.SettingsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination,
        modifier = modifier
    ) {
        composable<HomeDestination> { navBackstackEntry ->
            HomeScreen(
                onSettingsClick = {
                    navController.navigate(SettingsDestination)
                },
                onProfileClick = { username, fullName, gender ->
                    navController.navigate(ProfileDestination(username, fullName, gender))
                },
                modifier = Modifier.fillMaxSize()
            )
        }

        composable<SettingsDestination> { navBackstackEntry ->
            SettingsScreen(modifier = Modifier.fillMaxSize())
        }

        composable<ProfileDestination> { navBackstackEntry ->
            val profileDestination: ProfileDestination = navBackstackEntry.toRoute()
            ProfileScreen(
                username = profileDestination.username,
                fullName = profileDestination.fullName,
                gender = profileDestination.gender,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
