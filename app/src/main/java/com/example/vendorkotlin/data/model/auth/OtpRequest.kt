package com.example.vendorkotlin.data.model.auth

import com.google.gson.annotations.SerializedName

data class OtpRequest(
    val phone: String,
    val otp: String,
    @SerializedName("deviceUniqueKey")
    val deviceUniqueKey: String = "android_device_key"
)
