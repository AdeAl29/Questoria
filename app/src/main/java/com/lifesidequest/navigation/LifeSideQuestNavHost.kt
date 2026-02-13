package com.lifesidequest.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.lifesidequest.feature.achievement.AchievementRoute
import com.lifesidequest.feature.character.CharacterRoute
import com.lifesidequest.feature.dashboard.DashboardRoute
import com.lifesidequest.feature.onboarding.OnboardingRoute
import com.lifesidequest.feature.quest.QuestRoute
import com.lifesidequest.feature.settings.SettingsRoute

@Composable
fun LifeSideQuestNavHost(onboardingCompleted: Boolean) {
    val navController = rememberNavController()
    val startDestination = if (onboardingCompleted) {
        AppDestination.Dashboard.route
    } else {
        AppDestination.Onboarding.route
    }

    Scaffold(
        bottomBar = {
            val backStackEntry = navController.currentBackStackEntryAsState().value
            val currentDestination = backStackEntry?.destination
            val showBottomBar = currentDestination?.route != AppDestination.Onboarding.route
            if (showBottomBar) {
                BottomNavBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(AppDestination.Onboarding.route) {
                OnboardingRoute(
                    onOnboardingDone = {
                        navController.navigate(AppDestination.Dashboard.route) {
                            popUpTo(AppDestination.Onboarding.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(AppDestination.Dashboard.route) {
                DashboardRoute(
                    onNavigateToQuest = { navController.navigate(AppDestination.Quest.route) }
                )
            }
            composable(AppDestination.Quest.route) {
                QuestRoute()
            }
            composable(AppDestination.Character.route) {
                CharacterRoute()
            }
            composable(AppDestination.Achievement.route) {
                AchievementRoute()
            }
            composable(AppDestination.Settings.route) {
                SettingsRoute()
            }
        }
    }
}

@Composable
private fun BottomNavBar(navController: NavHostController) {
    val backStackEntry = navController.currentBackStackEntryAsState().value
    val currentDestination = backStackEntry?.destination

    NavigationBar {
        bottomDestinations.forEach { destination ->
            val selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(destination.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(destination.icon, contentDescription = destination.label) },
                label = { Text(destination.label) },
            )
        }
    }
}
