package com.example.littlelemon

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.littlelemon.composables.Home
import com.example.littlelemon.composables.Onboarding
import com.example.littlelemon.composables.Profile

@Composable
fun MyNavigation(navController: NavHostController) {
    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences(UserPreferences.FILE_NAME, 0)
    }
    val startDestination = if (UserPreferences.isRegistered(preferences)) {
        HomeDestination.route
    } else {
        OnboardingDestination.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(OnboardingDestination.route) {
            Onboarding(navController = navController)
        }
        composable(HomeDestination.route) {
            Home(navController = navController)
        }
        composable(ProfileDestination.route) {
            Profile(navController = navController)
        }
    }
}
