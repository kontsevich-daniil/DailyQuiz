package com.example.dailyquiz.model

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.dailyquiz.model.dao.QuizHistoryDao
import com.example.dailyquiz.model.dbentity.QuizHistoryEntity

@Database(
    version = 8,
    entities = [
        QuizHistoryEntity::class,
    ],
    exportSchema = false
)
abstract class DailyQuizDB : RoomDatabase(){

    abstract fun getQuizHistoryDao(): QuizHistoryDao
}