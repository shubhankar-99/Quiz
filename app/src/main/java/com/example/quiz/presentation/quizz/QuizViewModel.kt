package com.example.quiz.presentation.quizz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quiz.domain.usecase.GetQuestionsUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuizViewModel(
    private val getQuestionsUseCase: GetQuestionsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(QuizState())
    val state = _state.asStateFlow()

    private var timerJob: Job? = null
    private var autoNextJob: Job? = null

    fun startQuiz() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            try {
                val questions = getQuestionsUseCase()
                if (questions.isEmpty()) {
                    _state.update { it.copy(isLoading = false, error = "No questions available") }
                    return@launch
                }

                _state.update {
                    it.copy(
                        questions = questions,
                        currentIndex = 0,
                        timeLeft = 10_000L,
                        isLoading = false
                    )
                }

                startTimer()

            } catch (e: Exception) {
                _state.update {
                    it.copy(isLoading = false, error = "Failed to load quiz. Check internet connection.")
                }
            }
        }
    }


    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_state.value.timeLeft > 0 && !_state.value.showAnswerResult && !_state.value.isFinished) {
                delay(1000)
                _state.update { it.copy(timeLeft = it.timeLeft - 1000) }
            }
            if (!_state.value.showAnswerResult && !_state.value.isFinished) {
                submitAnswer(autoSubmitted = true)
            }
        }
    }

    fun selectAnswer(answer: String) {
        _state.update { it.copy(selectedAnswer = answer) }
    }

    fun submitAnswer(autoSubmitted: Boolean = false) {
        timerJob?.cancel()
        autoNextJob?.cancel()

        val current = _state.value
        if (current.currentIndex !in current.questions.indices) return

        val correctAnswer = current.questions[current.currentIndex].correctAnswer
        val isCorrect = current.selectedAnswer == correctAnswer

        _state.update {
            it.copy(
                score = if (isCorrect) it.score + 1 else it.score,
                showAnswerResult = true,
                isAnswerCorrect = isCorrect
            )
        }

        autoNextJob = viewModelScope.launch {
            delay(1500)
            moveNext()
        }
    }

    private fun moveNext() {
        timerJob?.cancel()
        autoNextJob?.cancel()

        _state.update {
            if (it.currentIndex == it.questions.lastIndex) {
                it.copy(isFinished = true)
            } else {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedAnswer = null,
                    timeLeft = 10_000L,
                    showAnswerResult = false,
                    isAnswerCorrect = null
                )
            }
        }

        if (!_state.value.isFinished) {
            startTimer()
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        autoNextJob?.cancel()
    }
}
