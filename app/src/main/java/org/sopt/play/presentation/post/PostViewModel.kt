package org.sopt.play.presentation.post

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PostViewModel : ViewModel() {
    private val _state = MutableStateFlow(PostUiState())
    val state = _state.asStateFlow()

    init {
        loadPosts()
    }

    private  fun loadPosts() {


    }

    fun onSerchTextChange(text: String) {
        _state.update {
            it.copy(searchText = text)
        }
    }

}