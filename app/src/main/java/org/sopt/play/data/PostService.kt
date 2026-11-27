package org.sopt.play.data

import org.sopt.play.data.dto.BaseResponseDto
import org.sopt.play.data.dto.PostListResponseDto
import retrofit2.http.GET

interface PostService {

    @GET("posts")
    suspend fun getPosts(): BaseResponseDto<PostListResponseDto>
}