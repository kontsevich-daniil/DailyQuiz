package com.example.dailyquiz.model

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.dailyquiz.model.dao.QuizDao
import com.example.dailyquiz.model.dbentity.QuestionEntity
import com.example.dailyquiz.model.dbentity.QuizEntity

@Database(
    version = 11,
    entities = [
        QuizEntity::class,
        QuestionEntity::class,
    ],
    exportSchema = false
)
abstract class DailyQuizDB : RoomDatabase(){

    abstract fun getQuizHistoryDao(): QuizDao
}