package com.example.quiz.data.repository

import com.example.quiz.data.mapper.toDomain
import com.example.quiz.data.remote.QuestionApi
import com.example.quiz.domain.model.Question
import com.example.quiz.domain.repository.QuizRepository

class QuizRepositoryImpl(
    private val api: QuestionApi
) : QuizRepository {

    override suspend fun getQuestions(): List<Question> {
        return api.getQuestions(10).map { it.toDomain() }
    }
}
