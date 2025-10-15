package com.example.conference.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.conference.ui.screens.HomeScreen
import com.example.conference.ui.screens.ConferencesScreen
import com.example.conference.ui.screens.ConferenceDetailScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Главная", Icons.Default.Home)
    object Conferences : Screen("conferences", "Конференции", Icons.Default.Event)
    object ConferenceDetail : Screen("conference_detail/{conferenceId}", "Детали конференции", Icons.Default.Info)
}

val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Conferences
)

@Composable
fun ConferenceNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                bottomNavScreens.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = Screen.Home.route,
                    modifier = modifier.padding(innerPadding)
                ) {
                    composable(Screen.Home.route) {
                        HomeScreen()
                    }
                    composable(Screen.Conferences.route) {
                        ConferencesScreen(
                            onConferenceClick = { conferenceId ->
                                navController.navigate("conference_detail/$conferenceId")
                            }
                        )
                    }
                    composable(Screen.ConferenceDetail.route) { backStackEntry ->
                        val conferenceId = backStackEntry.arguments?.getString("conferenceId") ?: ""
                        ConferenceDetailScreen(
                            conferenceId = conferenceId,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }
    }
}