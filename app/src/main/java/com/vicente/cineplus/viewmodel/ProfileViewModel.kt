package com.vicente.cineplus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {
    private val _name = MutableStateFlow("Usuario CinePlus")
    val name: StateFlow<String> = _name

    private val _email = MutableStateFlow("test@cineplus.com")
    val email: StateFlow<String> = _email

    private val _photoUri = MutableStateFlow<String?>(null)
    val photoUri: StateFlow<String?> = _photoUri

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun updatePhoto(uri: String) {
        _photoUri.value = uri
    }

    fun loadProfile() {
        viewModelScope.launch {
            _isLoading.value = true
            // Simulación de GET /me desde Xano
            _name.value = "Vicente"
            _email.value = "test@cineplus.com"
            _isLoading.value = false
        }
    }
}