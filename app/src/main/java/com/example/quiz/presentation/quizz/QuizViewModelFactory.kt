package com.example.quiz.presentation.quizz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.quiz.di.AppModule

class QuizViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            return QuizViewModel(AppModule.getQuestionsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
