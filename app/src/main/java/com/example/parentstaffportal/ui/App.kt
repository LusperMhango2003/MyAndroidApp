package com.example.parentstaffportal.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.parentstaffportal.navigation.AppNavHost
import com.example.parentstaffportal.navigation.NavigationItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    val showBottomBar = currentRoute in NavigationItem.items.map { it.route }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("School Portal") })
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationItem.items.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = { navController.navigate(item.route) },
                            icon = { Icon(item.icon, null) },
                            label = { Text(item.title) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        AppNavHost(navController, Modifier.padding(padding))
    }
}
