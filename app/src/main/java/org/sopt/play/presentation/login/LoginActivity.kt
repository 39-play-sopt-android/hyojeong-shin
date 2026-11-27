package org.sopt.play.presentation.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.sopt.play.presentation.home.HomeActivity
import org.sopt.play.presentation.register.RegisterActivity
import org.sopt.play.ui.theme.PlaySoptTheme

class LoginActivity : ComponentActivity() {
    private val loginViewModel by viewModels<LoginViewModel>()

    private val registerLauncher=registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        result ->
        if (result.resultCode==RESULT_OK) {
            loginViewModel.onRegisterSuccess(
                email=result.data?.getStringExtra("email")?:"",
                password=result.data?.getStringExtra("pw")?:""
            )

        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaySoptTheme() {
                val state by loginViewModel.state.collectAsStateWithLifecycle()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(
                        state = state,
                        onEmailChange = { loginViewModel.onEmailChange(it) },
                        onPasswordChange = { loginViewModel.onPasswordChange(it) },
                        onLoginClick = {
                            if (loginViewModel.canLogin()) {
                                val intent = Intent(
                                    this@LoginActivity,
                                    HomeActivity::class.java
                                ).apply {
                                    flags =
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
                                }
                                startActivity(intent)
                            }

                        },
                        onRegisterClick = {
                            registerLauncher.launch(
                                Intent(this@LoginActivity, RegisterActivity::class.java)
                            )
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    PlaySoptTheme() {
        LoginScreen(
            state = LoginUiState(),
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
            onRegisterClick = {}
        )
    }
}