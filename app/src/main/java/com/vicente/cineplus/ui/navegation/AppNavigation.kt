package com.vicente.cineplus.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vicente.cineplus.ui.screens.HomeScreen
import com.vicente.cineplus.ui.screens.LoginScreen
import com.vicente.cineplus.ui.screens.ProfileScreen
import com.vicente.cineplus.viewmodel.HomeViewModel
import com.vicente.cineplus.viewmodel.LoginViewModel
import com.vicente.cineplus.viewmodel.ProfileViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController, LoginViewModel())
        }
        composable("home") {
            HomeScreen(navController, HomeViewModel())
        }
        composable("profile") {
            ProfileScreen(ProfileViewModel())
        }
    }
}