package com.example.quiz.presentation.quizz

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun QuizScreen(viewModel: QuizViewModel) {
    val state by viewModel.state.collectAsState()

    if (state.isFinished) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🎉 Final Score: ${state.score}/${state.questions.size}",
                style = MaterialTheme.typography.headlineMedium
            )
        }
        return
    }

    if (state.questions.isEmpty() || state.currentIndex !in state.questions.indices) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val question = state.questions[state.currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Question ${state.currentIndex + 1} of ${state.questions.size}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "⏱ ${state.timeLeft / 1000}s",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = question.text,
            style = MaterialTheme.typography.headlineSmall.copy(fontSize = 22.sp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        question.options.forEach { option ->
            val isSelected = option == state.selectedAnswer
            val isCorrect = option == question.correctAnswer

            val bgColor = when {
                state.showAnswerResult && isCorrect ->
                    MaterialTheme.colorScheme.primaryContainer
                state.showAnswerResult && isSelected && !isCorrect ->
                    MaterialTheme.colorScheme.errorContainer
                isSelected ->
                    MaterialTheme.colorScheme.secondaryContainer
                else ->
                    MaterialTheme.colorScheme.surfaceVariant
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !state.showAnswerResult) {
                        viewModel.selectAnswer(option)
                    },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = bgColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = option,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    if (state.showAnswerResult) {
                        if (isCorrect) {
                            Text(
                                text = "Correct ✅",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.bodySmall
                            )
                        } else if (isSelected && !isCorrect) {
                            Text(
                                text = "Incorrect ❌",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }


        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.submitAnswer() },
            enabled = state.selectedAnswer != null && !state.showAnswerResult,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }
    }
}
