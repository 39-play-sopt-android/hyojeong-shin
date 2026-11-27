package org.sopt.play.presentation.home

import android.R
import android.R.id.home
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key.Companion.H
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import org.sopt.play.presentation.home.component.HomeCategoryType
import org.sopt.play.presentation.home.component.HomeProductGrid
import org.sopt.play.presentation.home.component.HomeTopBar
import org.sopt.play.presentation.home.component.MainTabMenu
import org.sopt.play.ui.theme.PlaySoptTheme

@Composable
fun HomeScreen(
    state: HomeUiState,
    onMenuClick: (String) -> Unit,
    onChipClick: (HomeCategoryType) -> Unit,
    onLikeClick: (Int) -> Unit,
    modifier: Modifier= Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Column(modifier = Modifier.statusBarsPadding()) {
                HomeTopBar()
                MainTabMenu(
                    selectedMenu = state.selectedMenu,
                    onMenuClick = onMenuClick
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            HomeProductGrid(
                selectedChip = state.selectedChip,
                onChipClick = onChipClick,
                likedProducts = state.likedProducts,
                onLikeClick = onLikeClick,
            )
        }
    }
}





@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    PlaySoptTheme() {
        HomeScreen(
            state = HomeUiState(),
            onMenuClick = {},
            onChipClick = {},
            onLikeClick = {}
            )
    }
}
