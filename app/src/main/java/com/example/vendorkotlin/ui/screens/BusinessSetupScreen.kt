package com.example.vendorkotlin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.vendorkotlin.core.AppColors
import com.example.vendorkotlin.core.AppDimensions
import com.example.vendorkotlin.navigation.Screen
import com.example.vendorkotlin.ui.components.AppButton
import com.example.vendorkotlin.ui.components.AppTextField
import com.example.vendorkotlin.ui.components.BusinessHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessSetupScreen(navController: NavController) {
    var businessName by remember { mutableStateOf("") }
    var gstNumber by remember { mutableStateOf("") }
    var businessType by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("7059238072") } // Example pre-filled

    var expanded by remember { mutableStateOf(false) }
    val businessTypes = listOf("Retail", "Wholesale", "Service", "Other")

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.Background)
                .padding(paddingValues)
                .padding(horizontal = AppDimensions.PaddingLarge)
                .verticalScroll(rememberScrollState())
        ) {
            BusinessHeader()

            AppTextField(
                value = businessName,
                onValueChange = { businessName = it },
                label = "Business Name",
                placeholder = "Enter Business Name"
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            AppTextField(
                value = gstNumber,
                onValueChange = { gstNumber = it },
                label = "GST Number (Optional)",
                placeholder = "Enter GST Number"
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            // Business Type Dropdown
            Text(
                text = "Business Type",
                fontSize = AppDimensions.TextSizeSmall,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                color = AppColors.Primary
            )
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = businessType,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text("Select Business Type", color = AppColors.GrayLight) },
                    trailingIcon = {
                        Icon(
                            Icons.Filled.ArrowDropDown,
                            contentDescription = null,
                            tint = AppColors.Primary
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(AppDimensions.CornerRadius),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AppColors.Primary,
                        unfocusedBorderColor = AppColors.GrayLight
                    )
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    businessTypes.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type) },
                            onClick = {
                                businessType = type
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            AppTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email (Optional)",
                placeholder = "Enter Email"
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingMedium))

            AppTextField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                label = "Phone Number",
                placeholder = "Enter Phone Number",
                trailingIcon = {
                    Icon(
                        Icons.Filled.CheckCircle,
                        contentDescription = "Verified",
                        tint = Color(0xFF4CAF50)
                    )
                }
            )

            Spacer(modifier = Modifier.height(AppDimensions.PaddingExtraLarge))

            AppButton(
                text = "CONTINUE",
                onClick = {
                    navController.navigate(Screen.BusinessAddress.route)
                }
            )
            
            Spacer(modifier = Modifier.height(AppDimensions.PaddingLarge))
        }
    }
}
