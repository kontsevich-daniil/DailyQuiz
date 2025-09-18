package com.example.dailyquiz.model.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.dailyquiz.model.dbentity.QuizHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizHistoryDao: BaseDao<QuizHistoryEntity> {

    @Query("SELECT * from quiz_record ORDER BY quiz_name")
    fun getAll(): Flow<List<QuizHistoryEntity>>

    @Query("SELECT * from quiz_record WHERE id LIKE :id")
    suspend fun getById(id: Long): QuizHistoryEntity

    @Query("DELETE FROM quiz_record WHERE id = :id")
    suspend fun deleteById(id: Long)
}