package com.example.dailyquiz.model.dbentity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.dailyquiz.model.dbutils.DBDateTimeConverters
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Entity(tableName = "quiz_record")
data class QuizEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "quiz_name") val quizName: String,
    @ColumnInfo(name = "stars") val stars: Int,
    @field:TypeConverters(DBDateTimeConverters::class)
    @ColumnInfo(name = "time_finish") val timeFinish: LocalDateTime,
){
    fun getTime(): String {
        val formatter = DateTimeFormatter.ofPattern("HH:mm")
        return timeFinish.format(formatter)
    }

    fun getDate(): String {
        val formatter = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH)
        return timeFinish.format(formatter)
    }
}
