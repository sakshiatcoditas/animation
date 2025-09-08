package com.example.animation.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.animation.ContentScreen
import com.example.animation.HomeScreen
import com.example.animation.InfiniteScreen
import com.example.animation.LookFeelScreen
import com.example.animation.NavigationAnimScreen
import com.example.animation.SizeScreen
import com.example.animation.TextScreen
import com.example.animation.VisibilityScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.Visibility.route) { VisibilityScreen() }
        composable(Screen.LookFeel.route) { LookFeelScreen() }
        composable(Screen.Size.route) { SizeScreen() }
        composable(Screen.Text.route) { TextScreen() }
        composable(Screen.Content.route) { ContentScreen() }
        composable(Screen.NavigationAnim.route) { NavigationAnimScreen() }
        composable(Screen.Infinite.route) { InfiniteScreen() }
    }
}