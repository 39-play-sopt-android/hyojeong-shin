package org.sopt.play.presentation.register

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.sopt.play.ui.theme.PlaySoptTheme
import org.sopt.play.ui.theme.SoptColor
import org.sopt.play.ui.theme.SoptTypography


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
                    if (state.emailError) SoptColor.Red
                    else SoptColor.Gray5,
                unfocusedBorderColor = SoptColor.Gray2
            )
        )
        if (state.emailError) {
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
                    if (state.passwordError) SoptColor.Red
                    else SoptColor.Gray5,
                unfocusedBorderColor = SoptColor.Gray2
            ),
            visualTransformation = PasswordVisualTransformation(),
        )
        if (state.passwordError) {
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
                    if (state.confirmPasswordError) SoptColor.Red
                    else SoptColor.Gray5,
                unfocusedBorderColor = SoptColor.Gray2,
            ),
            visualTransformation = PasswordVisualTransformation()
        )

        if (state.confirmPasswordError) {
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