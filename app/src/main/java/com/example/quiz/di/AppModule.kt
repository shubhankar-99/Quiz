package com.example.quiz.di

import com.example.quiz.data.remote.QuestionApi
import com.example.quiz.data.repository.QuizRepositoryImpl
import com.example.quiz.domain.usecase.GetQuestionsUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppModule {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://the-trivia-api.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(QuestionApi::class.java)

    private val repository = QuizRepositoryImpl(api)

    val getQuestionsUseCase = GetQuestionsUseCase(repository)
}
