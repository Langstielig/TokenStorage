package com.example.laba2_bmu.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.laba2_bmu.ui.components.BottomNavigationBar
import com.example.laba2_bmu.ui.screens.NotSafeScreen
import com.example.laba2_bmu.ui.screens.SafeScreen

@Composable
fun TokenApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.NotSafe.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.NotSafe.route) {
                NotSafeScreen()
            }
            composable(Screen.Safe.route) {
                SafeScreen()
            }
        }
    }
}