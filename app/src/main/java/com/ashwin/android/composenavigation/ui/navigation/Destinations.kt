package com.ashwin.android.composenavigation.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object HomeDestination

@Serializable
data object SettingsDestination

@Serializable
data class ProfileDestination(
    val username: String,
    val fullName: String,
    val gender: String
)
