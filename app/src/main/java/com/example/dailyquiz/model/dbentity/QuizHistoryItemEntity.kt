package com.example.dailyquiz.model.dbentity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_record_item")
data class QuizHistoryItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "question") val noteName: String,
    @ColumnInfo(name = "answers") val iconIndex: List<String>,
)
