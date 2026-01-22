package com.example.quiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.quiz.presentation.quizz.QuizScreen
import com.example.quiz.presentation.quizz.QuizViewModel
import com.example.quiz.presentation.quizz.QuizViewModelFactory
import com.example.quiz.presentation.start.StartScreen

class MainActivity : ComponentActivity() {

    private val viewModel: QuizViewModel by viewModels {
        QuizViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val state by viewModel.state.collectAsState()

            if (state.questions.isEmpty() && !state.isFinished) {
                StartScreen(viewModel)
            } else {
                QuizScreen(viewModel)
            }
        }
    }
}
