package com.vicente.cineplus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vicente.cineplus.data.local.AppDatabase
import com.vicente.cineplus.data.local.User
import com.vicente.cineplus.data.remote.ApiClient
import com.vicente.cineplus.data.remote.AuthApi
import com.vicente.cineplus.data.remote.LoginRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val api: AuthApi = ApiClient.authApi,
    private val db: AppDatabase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState>(UiState.Idle)
    val state: StateFlow<UiState> = _state

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                val response = api.login(LoginRequest(email, password))
                db.userDao().insert(
                    User(
                        id = response.user.id,
                        email = response.user.email,
                        name = response.user.name
                    )
                )
                _state.value = UiState.Success
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Error de red")
            }
        }
    }

    sealed class UiState {
        object Idle : UiState()
        object Loading : UiState()
        object Success : UiState()
        data class Error(val msg: String) : UiState()
    }
}