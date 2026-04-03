package com.example.quizapi

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun QuizScreen(viewModel: QuizViewModel = viewModel()) {

    val questions = viewModel.questions

    if (questions.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    if (viewModel.showResult) {
        ResultScreen(viewModel.score, questions.size) {
            viewModel.restartQuiz()
        }
        return
    }

    val question = questions[viewModel.currentIndex]

    val options = remember(question) {
        (question.incorrect_answers + question.correct_answer).shuffled()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        // Progress bar
        LinearProgressIndicator(
            progress = (viewModel.currentIndex + 1).toFloat() / questions.size,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        // Timer display
        Text(
            text = "Time left: ${viewModel.timeLeft}s",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(20.dp))

        // Animated Question
        AnimatedContent(
            targetState = question.question,
            label = "questionAnimation"
        ) { targetQuestion ->

            Text(
                text = targetQuestion,
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Spacer(Modifier.height(20.dp))

        options.forEach { option ->

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),

                onClick = {
                    viewModel.answerQuestion(option)
                }
            ) {
                Text(option)
            }
        }

        Spacer(Modifier.height(20.dp))

        Text("Score: ${viewModel.score}")
    }
}