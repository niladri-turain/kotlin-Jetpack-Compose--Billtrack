package com.example.vendorkotlin.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Otp : Screen("otp")
    object BusinessSetup : Screen("business_setup")
    object BusinessAddress : Screen("business_address")
}
