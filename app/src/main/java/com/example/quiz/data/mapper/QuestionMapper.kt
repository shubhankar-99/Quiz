package com.example.quiz.data.mapper

import com.example.quiz.data.remote.QuestionDto
import com.example.quiz.domain.model.Question

fun QuestionDto.toDomain(): Question {
    return Question(
        id = id,
        text = question.text,
        correctAnswer = correctAnswer,
        options = (incorrectAnswers + correctAnswer).shuffled()
    )
}
