package com.example.vendorkotlin.data.model.auth

data class OtpResponse(
    val message: String,
    val status: Boolean,
    val token: String?,
    val data: UserData?
)

data class UserData(
    val id: Int,
    val businessId: Int?,
    val name: String?,
    val phone: String,
    val email: String?,
    val otp: String?,
    val role: String?,
    val isActive: Boolean,
    val otpExpiry: String?,
    val pendingPhone: String?,
    val phoneChangeOtp: String?,
    val phoneChangeOtpExpiry: String?,
    val createdAt: String?,
    val updatedAt: String?
)
