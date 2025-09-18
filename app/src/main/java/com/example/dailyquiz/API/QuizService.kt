package com.example.dailyquiz.API

import com.example.dailyquiz.API.Data.QuizData
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface QuizService {

    @GET("/api.php")
    suspend fun getRandomQuiz(@Query("amount") id: Int): Response<QuizData>
}