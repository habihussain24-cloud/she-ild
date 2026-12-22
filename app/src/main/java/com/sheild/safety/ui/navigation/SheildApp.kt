
package com.sheild.safety.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sheild.safety.ui.screens.ContactsScreen
import com.sheild.safety.ui.screens.HomeScreen
import com.sheild.safety.ui.theme.*

@Composable
fun SheildApp(
    contactViewModel: com.sheild.safety.ui.viewmodel.ContactViewModel,
    emergencyViewModel: com.sheild.safety.ui.viewmodel.EmergencyViewModel
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        containerColor = SheildBackground,
        bottomBar = {
            NavigationBar(
                containerColor = SheildWhite,
                contentColor = SheildBurgundy,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = currentRoute == "home",
                    onClick = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = { Text("Home") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SheildBurgundy,
                        selectedTextColor = SheildBurgundy,
                        indicatorColor = SheildLightRose,
                        unselectedIconColor = SheildMuted,
                        unselectedTextColor = SheildMuted
                    )
                )

                NavigationBarItem(
                    selected = currentRoute == "contacts",
                    onClick = {
                        navController.navigate("contacts") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = "Contacts"
                        )
                    },
                    label = { Text("Contacts") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SheildBurgundy,
                        selectedTextColor = SheildBurgundy,
                        indicatorColor = SheildLightRose,
                        unselectedIconColor = SheildMuted,
                        unselectedTextColor = SheildMuted
                    )
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(emergencyViewModel)
            }

            composable("contacts") {
                ContactsScreen(contactViewModel)
            }
        }
    }
}
