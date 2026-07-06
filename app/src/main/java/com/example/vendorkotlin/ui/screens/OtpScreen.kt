package com.example.vendorkotlin.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.vendorkotlin.R
import com.example.vendorkotlin.core.AppColors
import com.example.vendorkotlin.core.AppDimensions
import com.example.vendorkotlin.ui.components.AppButton
import com.example.vendorkotlin.ui.components.OtpTextField

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vendorkotlin.viewmodel.LoginViewModel
import com.example.vendorkotlin.viewmodel.LoginState
import kotlinx.coroutines.launch

@Composable
fun OtpScreen(
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
) {
    var otpValue by remember { mutableStateOf("") }
    val loginState by viewModel.loginState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(loginState) {
        when (loginState) {
            is LoginState.OtpSuccess -> {
                scope.launch {
                    snackbarHostState.showSnackbar((loginState as LoginState.OtpSuccess).message)
                    viewModel.resetState()
                    // Stay on screen or navigate as needed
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

            // Actual OTP Illustration
            Image(
                painter = painterResource(id = R.drawable.verify_otp),
                contentDescription = null,
                modifier = Modifier.size(250.dp)
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            Text(
                text = "Verify OTP",
                fontSize = AppDimensions.TextSizeExtraLarge,
                fontWeight = FontWeight.Bold,
                color = AppColors.TextPrimary
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            Text(
                text = "Please enter the 4-digit code sent to your phone number: ${viewModel.phoneNumber}",
                fontSize = AppDimensions.TextSizeMedium,
                textAlign = TextAlign.Center,
                color = AppColors.TextSecondary
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            OtpTextField(
                otpText = otpValue,
                onOtpTextChange = { otpValue = it },
                otpCount = 4
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            if (loginState is LoginState.Loading) {
                CircularProgressIndicator(color = AppColors.Primary)
            } else {
                AppButton(
                    text = "VERIFY",
                    onClick = {
                        if (otpValue.length == 4) {
                            viewModel.verifyOtp(otpValue)
                        } else {
                            scope.launch {
                                snackbarHostState.showSnackbar("Please enter a 4-digit OTP")
                            }
                        }
                    }
                )
            }
            
            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))
            
            Text(
                text = "Resend Code",
                color = AppColors.Primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(AppDimensions.PaddingSmall)
            )
        }
    }
}
