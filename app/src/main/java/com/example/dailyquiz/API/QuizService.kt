package com.example.dailyquiz.API

import com.example.dailyquiz.API.Data.QuizData
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface QuizService {

    @GET("api.php?amount={count}")
    fun getRandomQuiz(@Path("count") id: Int): Call<QuizData>
}