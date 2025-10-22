package com.example.dailyquiz.model.dao

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE

interface BaseDao<T> {

    @Insert(onConflict = REPLACE)
    suspend fun insertObj(obj: T)

    @Delete
    suspend fun deleteObj(obj: T)
}