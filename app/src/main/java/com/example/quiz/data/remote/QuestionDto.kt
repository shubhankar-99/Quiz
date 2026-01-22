package com.example.quiz.data.remote

data class QuestionDto(
    val id: String,
    val category: String,
    val correctAnswer: String,
    val incorrectAnswers: List<String>,
    val question: QuestionTextDto,
    val difficulty: String,
    val type: String
)