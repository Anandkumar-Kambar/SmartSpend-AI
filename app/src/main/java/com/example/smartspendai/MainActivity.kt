package com.example.smartspendai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.smartspendai.ui.*
import com.example.smartspendai.ui.theme.SmartSpendAITheme
import com.example.smartspendai.model.Expense

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartSpendAITheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    var isLoggedIn by remember { mutableStateOf(false) }
    var userName by remember { mutableStateOf("") }
    val expenses = remember {
        mutableStateListOf(
            Expense(1, 15.0, "Food", "Lunch at cafe", "Today"),
            Expense(2, 5.0, "Travel", "Bus fare", "Today"),
            Expense(3, 120.0, "Shopping", "New shoes", "Yesterday")
        )
    }

    if (!isLoggedIn) {
        LoginScreen(onLoginSuccess = { name ->
            userName = name
            isLoggedIn = true
        })
    } else {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentDestination = navBackStackEntry?.destination
                    
                    val items = listOf(
                        Screen.Home,
                        Screen.History,
                        Screen.Profile
                    )
                    
                    items.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = null) },
                            label = { Text(screen.label) },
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
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Home.route) {
                    HomeScreen(userName = userName, expenses = expenses)
                }
                composable(Screen.History.route) {
                    HistoryScreen(expenses = expenses)
                }
                composable(Screen.Profile.route) {
                    ProfileScreen(
                        userName = userName,
                        onUpdateProfile = { newName, _ ->
                            userName = newName
                        }
                    )
                }
            }
        }
    }
}

sealed class Screen(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    data object Home : Screen("home", "Home", Icons.Default.Home)
    data object History : Screen("history", "History", Icons.Default.History)
    data object Profile : Screen("profile", "Profile", Icons.Default.Person)
}
