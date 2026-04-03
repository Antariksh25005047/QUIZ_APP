package com.example.quizapi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.*
import android.os.CountDownTimer

class QuizViewModel : ViewModel() {

    var questions by mutableStateOf<List<Question>>(emptyList())
        private set

    var currentIndex by mutableStateOf(0)
    var score by mutableStateOf(0)
    var showResult by mutableStateOf(false)

    var timeLeft by mutableStateOf(10)

    private var timer: CountDownTimer? = null

    init {
        fetchQuestions()
    }

    private fun fetchQuestions() {

        viewModelScope.launch {

            try {
                val response = RetrofitInstance.api.getQuestions()
                questions = response.results
                startTimer()
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    fun answerQuestion(selected: String) {

        val question = questions[currentIndex]

        if (selected == question.correct_answer) {
            score++
        }

        nextQuestion()
    }

    private fun nextQuestion() {

        timer?.cancel()

        if (currentIndex < questions.size - 1) {
            currentIndex++
            startTimer()
        } else {
            showResult = true
        }
    }

    private fun startTimer() {

        timeLeft = 10

        timer = object : CountDownTimer(10000, 1000) {

            override fun onTick(millisUntilFinished: Long) {
                timeLeft = (millisUntilFinished / 1000).toInt()
            }

            override fun onFinish() {
                nextQuestion()
            }

        }.start()
    }

    fun restartQuiz() {
        currentIndex = 0
        score = 0
        showResult = false
        startTimer()
    }
}