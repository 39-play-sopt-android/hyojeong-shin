package org.sopt.play.presentation.register

import android.R.attr.name
import android.R.attr.password
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.sopt.play.ui.theme.SoptColor
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.sopt.play.ui.theme.PlaySoptTheme
import org.sopt.play.ui.theme.SoptTypography

class RegisterActivity : ComponentActivity() {
    private val registerViewModel by viewModels<RegisterViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaySoptTheme() {
                val state by registerViewModel.uiState.collectAsStateWithLifecycle()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RegisterScreen(
                       state = state,
                        onNameChange = registerViewModel::onNameChange,
                        onEmailChange = registerViewModel::onEmailChange,
                        onPasswordChange = registerViewModel::onPasswordChange,
                        onConfirmPwChange = registerViewModel::onConfirmPwChange,
                        modifier = Modifier.padding(innerPadding),
                        onRegisterClick={ email, pw ->
                            intent.putExtra("email", email)
                            intent.putExtra("pw",pw)
                            setResult(RESULT_OK, intent)
                            finish()
                        })
                }
            }
        }
    }
}




@Preview(showBackground = true)
@Composable
private fun RegisterScreenPreview() {
    PlaySoptTheme() {
        RegisterScreen(
            state = RegisterUiState(),
            onNameChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onConfirmPwChange = {},
            onRegisterClick = {email, password ->}
        )
    }
}
