package com.example.quiz.domain.usecase

import com.example.quiz.domain.repository.QuizRepository

class GetQuestionsUseCase(
    private val repository: QuizRepository
) {
    suspend operator fun invoke() = repository.getQuestions()
}
