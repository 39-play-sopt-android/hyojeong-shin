package org.sopt.play.presentation.post

import android.text.TextUtils.isEmpty
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.sopt.play.R
import org.sopt.play.ui.theme.SoptColor
import org.sopt.play.ui.theme.SoptTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostBottomSheet(
    titleState: TextFieldState,
    contentState: TextFieldState,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        containerColor = SoptColor.White,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(12.dp))

            Icon(
                painter = painterResource(R.drawable.rectangle_7),
                contentDescription = null,
                modifier = Modifier.size(width = 36.dp, height = 4.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "제목",
                color = SoptColor.Gray6,
                style = SoptTypography.sb16,
            )

            BasicTextField(
                state = titleState,
                inputTransformation = InputTransformation.maxLength(20),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 2.dp,
                        color = SoptColor.Gray2,
                        shape = RoundedCornerShape(12.dp),
                    ),
                decorator = { innerTextField ->
                    Box(
                        modifier = Modifier.padding(16.dp),
                    ) {
                        if (titleState.text.isEmpty()) {
                            Text(
                                text = "제목을 입력하세요.",
                                color = SoptColor.Gray2,
                            )
                        }
                        innerTextField()
                    }
                },
            )
            Spacer(Modifier.height(6.dp))

            BasicTextField(
                state = contentState,
                inputTransformation = InputTransformation.maxLength(20),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 2.dp,
                        color = SoptColor.Gray2,
                        shape = RoundedCornerShape(12.dp),
                    ),
                decorator = { innerTextField ->
                    Box(
                        modifier = Modifier.padding(16.dp),
                    ) {
                        if (contentState.text.isEmpty()) {
                            Text(
                                text = "내용을 입력하세요.",
                                color = SoptColor.Gray2,
                            )
                        }
                        innerTextField()
                    }
                },
            )

        }
    }
}