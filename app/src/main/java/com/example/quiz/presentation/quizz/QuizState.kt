package com.example.quiz.presentation.quizz

import com.example.quiz.domain.model.Question

data class QuizState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswer: String? = null,
    val score: Int = 0,
    val timeLeft: Long = 0L,
    val isFinished: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val showAnswerResult: Boolean = false,
    val isAnswerCorrect: Boolean? = null
)

