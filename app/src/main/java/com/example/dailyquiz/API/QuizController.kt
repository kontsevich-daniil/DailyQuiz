package com.example.dailyquiz.API

import com.example.dailyquiz.API.Data.QuizData
import retrofit2.Call
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject

class QuizController @Inject constructor(private val quizService : QuizService)  {

    suspend fun requestRandomQuiz(count: Int): Response<QuizData>? {
        val response = quizService.getRandomQuiz(count)
        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                return response
            }
        }
        return null
    }
}