package com.example.vendorkotlin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.vendorkotlin.data.repository.LoginRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class LoginSuccess(val message: String) : LoginState()
    data class OtpSuccess(val message: String) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(private val repository: LoginRepository = LoginRepository()) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    var phoneNumber: String = ""
        private set

    fun login(phone: String) {
        phoneNumber = phone
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val response = repository.login(phone)
                if (response.isSuccessful && response.body()?.status == true) {
                    _loginState.value = LoginState.LoginSuccess(response.body()?.message ?: "OTP sent successfully")
                } else {
                    _loginState.value = LoginState.Error(response.body()?.message ?: "Failed to send OTP")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }

    fun verifyOtp(otp: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val response = repository.verifyOtp(phoneNumber, otp)
                if (response.isSuccessful && response.body()?.status == true) {
                    _loginState.value = LoginState.OtpSuccess(response.body()?.message ?: "Login successful")
                } else {
                    _loginState.value = LoginState.Error(response.body()?.message ?: "Invalid OTP")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }

    fun resetState() {
        _loginState.value = LoginState.Idle
    }
}
