package com.example.vendorkotlin.data.remote

import com.example.vendorkotlin.data.model.auth.LoginRequest
import com.example.vendorkotlin.data.model.auth.LoginResponse
import com.example.vendorkotlin.data.model.auth.OtpRequest
import com.example.vendorkotlin.data.model.auth.OtpResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("auth/verify")
    suspend fun verifyOtp(@Body request: OtpRequest): Response<OtpResponse>
}
