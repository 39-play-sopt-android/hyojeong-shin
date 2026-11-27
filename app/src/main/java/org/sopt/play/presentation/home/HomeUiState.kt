package org.sopt.play.presentation.home

import org.sopt.play.presentation.home.component.HomeCategoryType
import org.sopt.play.presentation.home.component.HomeMenuType

data class HomeUiState(
    val selectedMenu: HomeMenuType = HomeMenuType.HOME,
    val selectedChip: HomeCategoryType = HomeCategoryType.ALL,
    val likedProducts: Set<Int> = emptySet(),
)