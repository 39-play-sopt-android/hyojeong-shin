package org.sopt.play.core

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.sopt.play.ui.theme.SoptColor
import org.sopt.play.ui.theme.SoptTypography

@Composable
fun PlaySoptButton(
    text: String,
    onClik: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    textStyle: TextStyle = SoptTypography.sb14,
) {
    Text(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color = if (isEnabled) SoptColor.Black else SoptColor.Gray1)
            .clickable(enabled = isEnabled, onClick = onClik)
            .padding(all = 16.dp),
        text = text,
        textAlign = TextAlign.Center,
        color = if (isEnabled) SoptColor.Gray1 else SoptColor.Gray3,
        style = textStyle,
    )
}
