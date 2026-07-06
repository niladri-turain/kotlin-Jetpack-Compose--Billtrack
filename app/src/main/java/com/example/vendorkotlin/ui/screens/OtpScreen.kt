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

@Composable
fun OtpScreen(navController: NavController) {
    var otpValue by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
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
            text = "Please enter the 4-digit code sent to your phone number",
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

        AppButton(
            text = "VERIFY",
            onClick = {
                if (otpValue.length == 4) {
                    // Navigate to Home or Dashbaord
                }
            }
        )
        
        Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))
        
        Text(
            text = "Resend Code",
            color = AppColors.Primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(AppDimensions.PaddingSmall)
        )
    }
}
