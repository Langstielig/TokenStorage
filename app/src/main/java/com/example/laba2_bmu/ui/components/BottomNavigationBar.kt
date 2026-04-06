package com.example.laba2_bmu.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.laba2_bmu.navigation.Screen

@Composable
fun BottomNavigationBar(navController: NavController) {
    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate(Screen.NotSafe.route)
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = ""
                )
            }
        )
        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate(Screen.Safe.route)
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = ""
                )
            }
        )
    }
}