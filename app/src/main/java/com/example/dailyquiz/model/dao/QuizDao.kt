package com.example.dailyquiz.model.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import androidx.room.Transaction
import com.example.dailyquiz.model.dbentity.QuestionEntity
import com.example.dailyquiz.model.dbentity.QuizEntity
import com.example.dailyquiz.model.relations.QuizWithQuestions
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizDao: BaseDao<QuizEntity> {

    @Insert(onConflict = REPLACE)
    suspend fun insertQuiz(quizEntity: QuizEntity): Long

    @Insert(onConflict = REPLACE)
    suspend fun insertQuestion(questionEntity: QuestionEntity)

    @Query("SELECT * from quiz_record ORDER BY time_finish")
    fun getAllQuiz(): Flow<List<QuizEntity>>

    @Query("SELECT * from quiz_record WHERE id LIKE :id")
    suspend fun getQuizById(id: Long): QuizEntity

    @Query("DELETE FROM quiz_record WHERE id = :id")
    suspend fun deleteQuizById(id: Long)

    @Transaction
    @Query("SELECT * FROM quiz_record WHERE id = :quizId")
    fun getQuizWithQuestions(quizId: Long): Flow<List<QuizWithQuestions>>
}