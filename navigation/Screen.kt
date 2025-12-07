package com.mario.battleship.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Battles : Screen("battles")
    object Settings : Screen("settings")
}
