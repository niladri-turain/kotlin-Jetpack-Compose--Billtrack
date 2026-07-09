package com.example.vendorkotlin.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.vendorkotlin.ui.screens.BusinessAddressScreen
import com.example.vendorkotlin.ui.screens.BusinessSetupScreen
import com.example.vendorkotlin.ui.screens.LoginScreen
import com.example.vendorkotlin.ui.screens.OnboardingScreen
import com.example.vendorkotlin.ui.screens.OtpScreen
import com.example.vendorkotlin.ui.screens.SplashScreen

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vendorkotlin.viewmodel.LoginViewModel

@Composable
fun AppNavGraph(navController: NavHostController) {
    val authViewModel: LoginViewModel = viewModel()
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController = navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController = navController, viewModel = authViewModel)
        }
        composable(Screen.Otp.route) {
            OtpScreen(navController = navController, viewModel = authViewModel)
        }
        composable(Screen.BusinessSetup.route) {
            BusinessSetupScreen(navController = navController)
        }
        composable(Screen.BusinessAddress.route) {
            BusinessAddressScreen(navController = navController)
        }
    }
}
