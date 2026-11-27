package org.sopt.play.presentation.home.component

import android.R.attr.maxLines
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import org.sopt.play.ui.theme.SoptColor
import org.sopt.play.ui.theme.SoptTypography

@Composable
fun HomeCategoryChip(
    text: String,
    isSelected: Boolean,
    onChipClick:()-> Unit,
    modifier: Modifier = Modifier,
) {
    Text(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(color = if (isSelected) SoptColor.Gray5 else SoptColor.White)
            .border(width = 1.dp,
                color = if (isSelected) SoptColor.Gray5
                else SoptColor.Gray2)
            .clickable(onClick = onChipClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        text = text,
        color = if (isSelected) SoptColor.White else SoptColor.Gray5,
        style = SoptTypography.m14,
        maxLines = 1
    )

}

enum class HomeCategoryType(val text: String) {
    ALL("전체"),
    TOP("상의"),
    PANTS("팬츠"),
    DRESS("원피스"),
    OUTER("아우터"),
    SKIRT("스커트"),
    SHOES("슈즈"),
    BAG("가방"),
    INNERWEAR("이너웨어/잠옷"),
    PHONE("폰꾸미기")
}

@Composable
fun HomeCategoryRow(
    selectedChip: HomeCategoryType,
    onChipClick: (HomeCategoryType) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 16.dp,
                vertical = 20.dp
            )
    ) {
        Text("신효정님을 위한 추천 아이템")

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            HomeCategoryType.entries.forEach { chip ->
                HomeCategoryChip(
                    text = chip.text,
                    isSelected = selectedChip == chip,
                    onChipClick = {onChipClick(chip)}
                )
            }
        }
    }
}