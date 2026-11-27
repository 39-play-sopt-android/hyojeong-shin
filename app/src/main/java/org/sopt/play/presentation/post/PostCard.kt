package org.sopt.play.presentation.post

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.sopt.play.ui.theme.SoptColor
import org.sopt.play.ui.theme.SoptTypography

@Composable
fun PostCard(
    post: PostUiModel,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(shape = RoundedCornerShape(20.dp))
            .background(
                color = SoptColor.Gray1
            )
            .padding(20.dp),
    ) {
        Text(
            text = "${post.author} | ${post.createdAt}",
            color = SoptColor.Gray3,
            style = SoptTypography.m14
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = post.title,
            style = SoptTypography.m18
        )

        Text(
            text = post.content,
            fontSize = 14.sp
        )
    }
}