package org.sopt.play.presentation.post

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val _state = MutableStateFlow(PostUiState())
    val state = _state.asStateFlow()

    init {
        loadPosts()
    }

    private fun loadPosts() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                )
            }
        }
    }

    fun onSearchTextChange(text: String) {
        _state.update {
            it.copy(searchText = text)
        }
    }

    fun showBottomSheet() {
        _state.update {
            it.copy(isBottomSheetVisible = true)
        }
    }

    fun hideBottomSheet() {
        _state.update {
            it.copy(isBottomSheetVisible = false)
        }
    }

    val titleState = TextFieldState()
    val contentState = TextFieldState()
}
