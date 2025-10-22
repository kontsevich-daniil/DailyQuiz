package com.example.dailyquiz.model.dbentity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "question_record")
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "quiz_id") val quizId: Long,
    @ColumnInfo(name = "question") val question: String,
    @ColumnInfo(name = "answers") val answers: String,
)
