package org.sopt.play.presentation.register

import android.util.Patterns
import kotlin.compareTo

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
) {
    val emailError: Boolean
        get() = !Patterns.EMAIL_ADDRESS.matcher(email).matches()
    val passwordError: Boolean
        get() = password.length < 6
    val confirmPasswordError: Boolean
        get() = confirmPassword != password

    val canRegister: Boolean
        get() = !emailError && !passwordError && !confirmPasswordError
}
