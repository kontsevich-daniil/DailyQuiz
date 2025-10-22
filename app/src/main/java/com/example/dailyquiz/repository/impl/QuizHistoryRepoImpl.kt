package com.example.dailyquiz.repository.impl

import com.example.dailyquiz.model.DailyQuizDB
import com.example.dailyquiz.model.dbentity.QuestionEntity
import com.example.dailyquiz.model.dbentity.QuizEntity
import com.example.dailyquiz.model.relations.QuizWithQuestions
import com.example.dailyquiz.repository.QuizHistoryRepo
import kotlinx.coroutines.flow.Flow

class QuizHistoryRepoImpl (db: DailyQuizDB): QuizHistoryRepo {

    val quizDao = db.getQuizHistoryDao()

    override suspend fun insertQuiz(quiz: QuizEntity): Long{
       return quizDao.insertQuiz(quiz)
    }

    override suspend fun insertQuestion(question: QuestionEntity){
        quizDao.insertQuestion(question)
    }

    override suspend fun getAllQuiz(): Flow<List<QuizEntity>> {
        return quizDao.getAllQuiz()
    }

    override suspend fun getQuizById(id: Long): QuizEntity{
        return quizDao.getQuizById(id)
    }

    override fun getQuizWithQuestions(id: Long): Flow<List<QuizWithQuestions>>{
        return quizDao.getQuizWithQuestions(id)
    }
}