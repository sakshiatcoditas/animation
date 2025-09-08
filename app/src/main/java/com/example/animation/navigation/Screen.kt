package com.example.animation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Visibility : Screen("visibility")
    object LookFeel : Screen("lookfeel")
    object Size : Screen("size")
    object Text : Screen("text")
    object Content : Screen("content")
    object NavigationAnim : Screen("navigationAnim")
    object Infinite : Screen("infinite")
}
