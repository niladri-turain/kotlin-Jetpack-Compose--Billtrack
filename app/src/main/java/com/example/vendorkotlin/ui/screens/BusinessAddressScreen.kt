package com.example.vendorkotlin.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.vendorkotlin.R
import com.example.vendorkotlin.core.AppColors
import com.example.vendorkotlin.core.AppDimensions
import com.example.vendorkotlin.ui.components.AppButton
import com.example.vendorkotlin.ui.components.AppTextField
import com.example.vendorkotlin.ui.components.BusinessHeader

@Composable
fun BusinessAddressScreen(navController: NavController) {
    var pincode by remember { mutableStateOf("743165") }
    var address by remember { mutableStateOf("sddsdd") }
    var city by remember { mutableStateOf("dssd") }
    var state by remember { mutableStateOf("West Bengal") }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.Background)
                .padding(paddingValues)
                .padding(horizontal = AppDimensions.PaddingLarge)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BusinessHeader()

            // Logo Upload Section
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .border(2.dp, AppColors.Primary, CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo), // Using existing logo as placeholder
                    contentDescription = "Business Logo",
                    modifier = Modifier.fillMaxSize().padding(15.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { /* Handle logo upload */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Primary.copy(alpha = 0.1f),
                    contentColor = AppColors.Primary
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(40.dp)
            ) {
                Icon(Icons.Default.FileUpload, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Upload Logo")
            }

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            AppTextField(
                value = pincode,
                onValueChange = { pincode = it },
                label = "",
                placeholder = "Pincode",
                trailingIcon = { Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50)) }
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            AppTextField(
                value = address,
                onValueChange = { address = it },
                label = "",
                placeholder = "Address",
                trailingIcon = { Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50)) }
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            AppTextField(
                value = city,
                onValueChange = { city = it },
                label = "",
                placeholder = "City",
                trailingIcon = { Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50)) }
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            AppTextField(
                value = state,
                onValueChange = { state = it },
                label = "",
                placeholder = "State",
                trailingIcon = { Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50)) }
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            AppButton(
                text = "PROCEED",
                onClick = {
                    /* Navigate to Dashboard or next step */
                }
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingLarge))
        }
    }
}
