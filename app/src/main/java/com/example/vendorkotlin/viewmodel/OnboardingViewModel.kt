package com.example.vendorkotlin.viewmodel

import androidx.lifecycle.ViewModel
import com.example.vendorkotlin.core.AppStrings
import com.example.vendorkotlin.model.OnboardingPage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import android.provider.Settings.Global.getString
import com.example.vendorkotlin.R

class OnboardingViewModel : ViewModel() {
    private val _pages = MutableStateFlow(
        listOf(
            OnboardingPage(
                image = R.drawable.onb1,
                title = AppStrings.WELCOME_TITLE,
                description = AppStrings.WELCOME_DESC
            ),
            OnboardingPage(
                image = R.drawable.onb2,
                title = "Manage Invoices",
                description = "Easily create and manage your invoices in one place."
            ),
            OnboardingPage(
                image = R.drawable.onb3,
                title = "Track Payments",
                description = "Keep track of all your payments and expenses effortlessly."
            )
        )
    )
    val pages: StateFlow<List<OnboardingPage>> = _pages
}
