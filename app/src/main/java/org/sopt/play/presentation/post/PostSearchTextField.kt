package org.sopt.play.presentation.post

import android.R.attr.contentDescription
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.sopt.play.R

@Composable
fun PostSearchTextField(
    value: String,
    onValueChange: (String) -> Unit,
) {
    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = value,
        onValueChange = onValueChange,
        shape = RoundedCornerShape(20.dp),
        placeholder = {Text("")},
        trailingIcon = {
            Icon(
                painter= painterResource(R.drawable.ic_search),
                contentDescription = null,)
        }
    )
}