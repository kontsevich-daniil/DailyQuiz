package com.example.dailyquiz.API

import com.example.dailyquiz.API.Data.QuizData
import retrofit2.Call
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class QuizController {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://opentdb.com/") // API
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: QuizService = retrofit.create(QuizService::class.java)

    suspend fun requestRandomQuiz(count: Int): Response<QuizData?>? {
        val response = apiService.getRandomQuiz(count).execute()
        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                return response
            }
        }
        return null
    }
}