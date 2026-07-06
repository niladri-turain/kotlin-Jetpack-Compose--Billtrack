package com.example.vendorkotlin.data.repository

import com.example.vendorkotlin.data.model.auth.LoginRequest
import com.example.vendorkotlin.data.model.auth.LoginResponse
import com.example.vendorkotlin.data.model.auth.OtpRequest
import com.example.vendorkotlin.data.model.auth.OtpResponse
import com.example.vendorkotlin.data.remote.RetrofitClient
import retrofit2.Response

class LoginRepository {
    suspend fun login(phone: String): Response<LoginResponse> {
        return RetrofitClient.apiService.login(LoginRequest(phone))
    }

    suspend fun verifyOtp(phone: String, otp: String): Response<OtpResponse> {
        return RetrofitClient.apiService.verifyOtp(OtpRequest(phone, otp))
    }
}
