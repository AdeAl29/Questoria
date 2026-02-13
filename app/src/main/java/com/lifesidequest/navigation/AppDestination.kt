package com.lifesidequest.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    data object Dashboard : AppDestination("dashboard", "Dashboard", Icons.Default.Home)
    data object Quest : AppDestination("quest", "Quests", Icons.Default.List)
    data object Character : AppDestination("character", "Character", Icons.Default.Person)
    data object Achievement : AppDestination("achievement", "Achievements", Icons.Default.Star)
    data object Settings : AppDestination("settings", "Settings", Icons.Default.Settings)

    data object Onboarding : AppDestination("onboarding", "Onboarding", Icons.Default.Person)
}

val bottomDestinations = listOf(
    AppDestination.Dashboard,
    AppDestination.Quest,
    AppDestination.Character,
    AppDestination.Achievement,
    AppDestination.Settings,
)
