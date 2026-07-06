package com.example.vendorkotlin.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.vendorkotlin.R
import com.example.vendorkotlin.core.AppColors
import com.example.vendorkotlin.core.AppDimensions
import com.example.vendorkotlin.core.AppStrings
import com.example.vendorkotlin.navigation.Screen
import com.example.vendorkotlin.ui.components.AppButton
import com.example.vendorkotlin.ui.components.AppTextField
import androidx.compose.ui.text.input.KeyboardType

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vendorkotlin.viewmodel.LoginViewModel
import com.example.vendorkotlin.viewmodel.LoginState
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
) {
    var phoneNumber by remember { mutableStateOf("") }
    val loginState by viewModel.loginState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(loginState) {
        when (loginState) {
            is LoginState.LoginSuccess -> {
                scope.launch {
                    snackbarHostState.showSnackbar((loginState as LoginState.LoginSuccess).message)
                    viewModel.resetState()
                    navController.navigate(Screen.Otp.route)
                }
            }
            is LoginState.Error -> {
                scope.launch {
                    snackbarHostState.showSnackbar((loginState as LoginState.Error).message)
                    viewModel.resetState()
                }
            }
            else -> {}
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.Background)
                .padding(paddingValues)
                .padding(AppDimensions.PaddingLarge),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Actual Login Illustration
            Image(
                painter = painterResource(id = R.drawable.login),
                contentDescription = null,
                modifier = Modifier.size(250.dp)
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            Text(
                text = AppStrings.LOGIN_TITLE,
                fontSize = AppDimensions.TextSizeExtraLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = AppColors.TextPrimary
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            Text(
                text = AppStrings.LOGIN_DESC,
                fontSize = AppDimensions.TextSizeMedium,
                textAlign = TextAlign.Center,
                color = AppColors.TextSecondary
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            AppTextField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                label = AppStrings.PHONE_NUMBER_LABEL,
                placeholder = AppStrings.PHONE_NUMBER_HINT,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = null,
                        tint = AppColors.Primary
                    )
                },
                trailingIcon = {
                    if (phoneNumber.length == 10) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = AppColors.Primary
                        )
                    }
                },
                keyboardType = KeyboardType.Phone
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            if (loginState is LoginState.Loading) {
                CircularProgressIndicator(color = AppColors.Primary)
            } else {
                AppButton(
                    text = AppStrings.GET_OTP,
                    onClick = {
                        if (phoneNumber.length == 10) {
                            viewModel.login(phoneNumber)
                        } else {
                            scope.launch {
                                snackbarHostState.showSnackbar("Please enter a valid 10-digit phone number")
                            }
                        }
                    }
                )
            }
        }
    }
}
