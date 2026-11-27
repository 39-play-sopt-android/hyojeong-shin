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

@Composable
fun RegisterScreen(
    state: RegisterUiState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPwChange: (String) -> Unit,
    modifier: Modifier= Modifier,
    onRegisterClick: (String, String) -> Unit
        )
{

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(top = 60.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "이메일로 회원가입",
            color = SoptColor.Black,
            style = SoptTypography.b28
        )

        Spacer(modifier = Modifier.height(40.dp))


        // 이름 입력

        Text("이름",
            color = SoptColor.Gray6,
            style = SoptTypography.sb16)

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.name,
            onValueChange = onNameChange,
            textStyle = SoptTypography.m18,
            placeholder = { Text(
                text = "홍길동",
                style = SoptTypography.m18,
                color= SoptColor.Gray2) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor =SoptColor.Gray5,
                unfocusedBorderColor = SoptColor.Gray2

            )
        )
        Spacer(modifier = Modifier.height(32.dp))


        // 이메일 입력
        Text("이메일주소",
            color = SoptColor.Gray6,
            style = SoptTypography.sb16)

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.email,
            onValueChange = onEmailChange,
            textStyle = SoptTypography.m18,
            placeholder = { Text(text = "abc@email.com",
                style = SoptTypography.m18,
                color= SoptColor.Gray2) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor =
                    if (state.email.isNotEmpty() && state.emailError) SoptColor.Red
                    else SoptColor.Gray5,
                unfocusedBorderColor = SoptColor.Gray2
            )
        )
        if (state.email.isNotEmpty() && state.emailError) {
            Text(text = "올바른 이메일을 입력해주세요.",
                style = SoptTypography.m18,
                color = SoptColor.Red)
        }


        Spacer(modifier = Modifier.height(32.dp))


        //비밀번호 입력
        Text("비밀번호",
            color = SoptColor.Gray6,
            style = SoptTypography.sb16)
        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.password,
            onValueChange = onPasswordChange,
            textStyle = SoptTypography.m18,
            placeholder = { Text(
                text = "6자 이상의 비밀번호",
                style = SoptTypography.m18,
                color= SoptColor.Gray2) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor =
                    if (state.password.isNotEmpty() && state.passwordError) SoptColor.Red
                    else SoptColor.Gray5,
                unfocusedBorderColor = SoptColor.Gray2
            ),
            visualTransformation = PasswordVisualTransformation(),
        )
        if (state.password.isNotEmpty() && state.passwordError) {
            Text(text = "비밀번호는 6자 이상 입력해주세요.",
                style = SoptTypography.m18,
                color= SoptColor.Red)
        }

        Spacer(modifier = Modifier.height(32.dp))


        // 비밀번호 확인
        Text("비밀번호 확인",
            color = SoptColor.Gray6,
            style = SoptTypography.sb16)
        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.confirmPassword,
            onValueChange = onConfirmPwChange,
            textStyle = SoptTypography.m18,
            placeholder = { Text("6자 이상의 비밀번호",
                style = SoptTypography.m18,
                color= SoptColor.Gray2) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor =
                    if (state.confirmPassword.isNotEmpty() && state.confirmPasswordError) SoptColor.Red
                    else SoptColor.Gray5,
                unfocusedBorderColor = SoptColor.Gray2,
            ),
            visualTransformation = PasswordVisualTransformation()
        )

        if (state.password.isNotEmpty() && state.confirmPasswordError) {
            Text(text = "비밀번호와 동일하게 입력해주세요.",
                style = SoptTypography.m18,
                color= SoptColor.Red)
        }

        Spacer(modifier = Modifier.height(32.dp))


        // 회원가입 버튼
        Button(
            onClick = {
                onRegisterClick(state.email, state.password)
            },
            enabled = state.canRegister,
            colors = ButtonDefaults.buttonColors(
                containerColor = SoptColor.Black,
                contentColor = SoptColor.Gray1,

                disabledContainerColor = SoptColor.Gray1,
                disabledContentColor = SoptColor.Gray3
            ),
            modifier= Modifier
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally)
        ) {
            Text("회원가입",
                style = SoptTypography.sb14)
        }


        }
    }




@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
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
