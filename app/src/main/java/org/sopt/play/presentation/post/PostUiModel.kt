package org.sopt.play.presentation.post

data class PostUiModel(
    val id: Long,
    val title: String,
    val content: String,
    val author: String,
    val createdAt: String,
)