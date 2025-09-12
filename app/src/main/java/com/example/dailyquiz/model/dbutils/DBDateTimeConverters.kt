package com.example.dailyquiz.model.dbutils

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room.TypeConverter
import java.time.LocalDateTime

class DBDateTimeConverters {

    @TypeConverter
    fun dateTimeToString(dateTime: LocalDateTime): String = dateTime.toString()

    @RequiresApi(Build.VERSION_CODES.O)
    @TypeConverter
    fun stringToDateTime(dateTimeString: String): LocalDateTime = LocalDateTime.parse(dateTimeString)

}