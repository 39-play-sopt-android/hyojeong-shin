package org.sopt.play.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.sopt.play.presentation.home.component.HomeProductGrid
import org.sopt.play.presentation.home.component.HomeTopBar
import org.sopt.play.presentation.home.component.MainTabMenu
import org.sopt.play.ui.theme.PlaySoptTheme

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    modifier: Modifier= Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Column(modifier = Modifier.statusBarsPadding()) {
                HomeTopBar()
                MainTabMenu(
                    selectedMenu = viewModel.selectedMenu,
                    onMenuClick = { menu -> viewModel.onMenuClick(menu) }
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
                selectedChip = viewModel.selectedChip,
                onChipClick = { chip -> viewModel.onChipClick(chip) },
                likedProducts = viewModel.likedProducts,
                onLikeClick = { index -> viewModel.onLikeClick(index) }
            )
        }
    }
}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PlaySoptTheme() {
        HomeScreen(HomeViewModel())
    }
}
