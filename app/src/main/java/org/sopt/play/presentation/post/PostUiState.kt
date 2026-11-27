package org.sopt.play.presentation.post

data class PostUiState(
    val posts: List<PostUiModel> = emptyList(),
    val searchText: String = "",
)