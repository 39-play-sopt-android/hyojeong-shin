package org.sopt.play.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object ServicePool {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://playsopt.o-r.kr/api/v1/")
        .addConverterFactory(
            Json {
                ignoreUnknownKeys = true
            }.asConverterFactory(
                "application/json".toMediaType()
            )
        )
        .build()

    val postService: PostService =
        retrofit.create(PostService::class.java)
}