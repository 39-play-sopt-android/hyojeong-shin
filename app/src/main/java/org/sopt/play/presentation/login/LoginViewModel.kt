package org.sopt.play.presentation.login

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel : ViewModel() {
    private val _state = MutableStateFlow(LoginUiState())
    val state = _state.asStateFlow()
    private var registeredEmail = ""
    private var registeredPassword = ""

    fun onEmailChange(value: String) {
        _state.update { it.copy(email = value) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value) }
    }

    fun onRegisterSuccess(email: String, password: String) {
        registeredEmail = email
        registeredPassword = password
        _state.update {
            it.copy(
                email = email,
                password = password
            )
        }
    }

    fun canLogin(): Boolean {
        return _state.value.email== registeredEmail&&
                _state.value.password==registeredPassword
    }
}