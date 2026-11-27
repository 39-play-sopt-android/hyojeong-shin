package org.sopt.play.presentation.register

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.sopt.play.ui.theme.PlaySoptTheme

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
