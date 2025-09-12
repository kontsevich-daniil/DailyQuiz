package com.example.dailyquiz.model.dbentity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.dailyquiz.model.dbutils.DBDateTimeConverters
import java.time.LocalDateTime

@Entity(tableName = "quiz_record")
data class QuizHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "quiz_name") val noteName: String,
    @ColumnInfo(name = "stars") val iconIndex: Int,
    @field:TypeConverters(DBDateTimeConverters::class)
    @ColumnInfo(name = "time_finish") val passwordLastUsedDate: LocalDateTime,
)
