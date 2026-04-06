package com.example.laba2_bmu.navigation

sealed class Screen(val route: String) {
    object NotSafe: Screen("not_safe_screen")
    object Safe: Screen("safe_screen")
}