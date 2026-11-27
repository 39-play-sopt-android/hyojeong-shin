package org.sopt.play.presentation.login

import android.util.Patterns

data class LoginUiState(
    val email: String = "",
    val password: String = "",
) {
    val emailError=!Patterns.EMAIL_ADDRESS.matcher(email).matches()
    val passwordError=password.length<6
}