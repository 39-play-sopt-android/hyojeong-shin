package org.sopt.play.presentation.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.sopt.play.presentation.home.component.HomeCategoryType

class HomeViewModel : ViewModel() {
    private val _state = MutableStateFlow(HomeUiState())
    val state = _state.asStateFlow()
    fun onLikeClick(index: Int) {
        _state.update {
            it.copy(
                likedProducts = if (index in it.likedProducts) {
                    it.likedProducts - index
                } else {
                    it.likedProducts + index
                }
            )
        }
    }

    fun onMenuClick(menu: String) {
        _state.update {
            it.copy(selectedMenu = menu)
        }
    }

    fun onChipClick(chip: HomeCategoryType) {
        _state.update {
            it.copy(selectedChip = chip)
        }
    }
}
