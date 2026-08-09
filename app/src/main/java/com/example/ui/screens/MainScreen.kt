package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.viewmodel.AuthViewModel

sealed class Screen(val route: String, val titleEn: String, val titleKn: String, val icon: ImageVector) {
    // Renter Flow
    object Home : Screen("home", "Home", "ಮುಖಪುಟ", Icons.Filled.Home)
    object Search : Screen("search", "Search", "ಹುಡುಕಾಟ", Icons.Filled.Search)
    object Bookings : Screen("bookings", "Bookings", "ಬುಕಿಂಗ್‌ಗಳು", Icons.Filled.List)
    object Profile : Screen("profile", "Profile", "ಪ್ರೊಫೈಲ್", Icons.Filled.Person)
    
    // Owner Flow
    object Dashboard : Screen("dashboard", "Dashboard", "ಡ್ಯಾಶ್‌ಬೋರ್ಡ್", Icons.Filled.Home)
    object Equipment : Screen("equipment", "Equipment", "ಉಪಕರಣಗಳು", Icons.Filled.Build)
    object Earnings : Screen("earnings", "Earnings", "ಗಳಿಕೆ", Icons.Filled.ShoppingCart)
}

@Composable
fun MainScreen(viewModel: AuthViewModel) {
    val navController = rememberNavController()
    val role by viewModel.roleFlow.collectAsState(initial = null)
    val language by viewModel.languageFlow.collectAsState(initial = "en")

    val isRenter = role == "RENTER"
    
    val items = if (isRenter) {
        listOf(Screen.Home, Screen.Search, Screen.Bookings, Screen.Profile)
    } else {
        listOf(Screen.Dashboard, Screen.Equipment, Screen.Bookings, Screen.Earnings, Screen.Profile)
    }

    Scaffold(
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 8.dp
            ) {
                NavigationBar(
                    containerColor = Color.Transparent,
                    modifier = Modifier.height(80.dp)
                ) {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route
                    items.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.titleEn) },
                            label = { Text(if (language == "kn") screen.titleKn else screen.titleEn, fontWeight = FontWeight.Bold) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.Gray
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = if (isRenter) Screen.Home.route else Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Renter Screens
            composable(Screen.Home.route) {
                HomeScreen(language)
            }
            composable(Screen.Search.route) {
                PlaceholderScreen("Search Screen")
            }
            composable(Screen.Bookings.route) {
                PlaceholderScreen("Bookings Screen")
            }
            composable(Screen.Profile.route) {
                ProfileScreen(viewModel, language)
            }
            
            // Owner Screens
            composable(Screen.Dashboard.route) {
                PlaceholderScreen("Owner Dashboard")
            }
            composable(Screen.Equipment.route) {
                PlaceholderScreen("Manage Equipment")
            }
            composable(Screen.Earnings.route) {
                PlaceholderScreen("Earnings")
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
    }
}
