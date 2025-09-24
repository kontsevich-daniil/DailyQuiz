package com.example.dailyquiz.repository

import com.example.dailyquiz.API.QuizController
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NetworkRep @Inject constructor(private val quizController: QuizController) {

    suspend fun getRandomQuiz(count: Int) = quizController.requestRandomQuiz(count)
}