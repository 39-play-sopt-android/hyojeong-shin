package org.sopt.play.presentation.home.component


import android.R
import android.R.attr.text
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.sopt.play.ui.theme.SoptColor
import org.sopt.play.ui.theme.SoptTypography
@Composable
fun TabMenuButton(
    text: String,
    isSelected: Boolean,
    onMenuClick:()-> Unit
) {
    TextButton(
        onClick = {onMenuClick},
        contentPadding = PaddingValues(
            horizontal = 16.dp, vertical = 8.dp),

    )
    {
        Text(
            text= text,
            color= if (isSelected) SoptColor.Black
            else SoptColor.Gray3,
            style= SoptTypography.m18)
    }
}

enum class HomeMenuType(val text: String) {
    DOUBLE_REWARD("2배적립"),
    HOME("홈"),
    SELECTED("셀렉티드"),
    BRAND("브랜드"),
    BEAUTY("뷰티"),
    LIFE("라이프"),
    RANKING("랭킹"),
}

@Composable
fun MainTabMenu(
    selectedMenu: HomeMenuType,
    onMenuClick: (HomeMenuType) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())

    ) {
        HomeMenuType.entries.forEach { menu ->
            TabMenuButton(
                text = menu.text,
                isSelected = selectedMenu == menu,
                onMenuClick = {onMenuClick(menu)},
            )
        }
    }
}
