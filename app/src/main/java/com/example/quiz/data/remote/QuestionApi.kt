package com.example.quiz.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface QuestionApi {

    @GET("v2/questions")
    suspend fun getQuestions(
        @Query("limit") limit: Int = 10
    ): List<QuestionDto>
}
