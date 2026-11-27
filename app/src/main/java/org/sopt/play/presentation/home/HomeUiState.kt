package org.sopt.play.presentation.home

import org.sopt.play.presentation.home.component.HomeCategoryType

data class HomeUiState(
    val selectedMenu: String = "홈",
    val selectedChip: HomeCategoryType = HomeCategoryType.ALL,
    val likedProducts: Set<Int> = emptySet(),
)