package com.example.quizapi


import retrofit2.http.GET

interface QuizApi {

    @GET("api.php?amount=10&type=multiple")
    suspend fun getQuestions(): QuestionResponse

}