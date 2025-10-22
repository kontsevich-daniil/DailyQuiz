package com.example.dailyquiz.repository

import com.example.dailyquiz.model.dbentity.QuestionEntity
import com.example.dailyquiz.model.dbentity.QuizEntity
import com.example.dailyquiz.model.relations.QuizWithQuestions
import kotlinx.coroutines.flow.Flow

interface QuizHistoryRepo {
    suspend fun insertQuiz(quiz: QuizEntity): Long
    suspend fun insertQuestion(question: QuestionEntity)
    suspend fun getQuizById(id: Long): QuizEntity
    suspend fun getAllQuiz(): Flow<List<QuizEntity>>
    fun getQuizWithQuestions(id: Long): Flow<List<QuizWithQuestions>>
}
