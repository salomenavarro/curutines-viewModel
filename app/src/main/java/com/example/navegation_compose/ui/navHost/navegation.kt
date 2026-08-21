package com.example.navegation_compose.ui.navHost

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navegation_compose.ui.screen.ItemsScreen

@Composable
fun Navegation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "items"
    ) {
        composable(route = "items") {
            ItemsScreen()
        }
    }
}