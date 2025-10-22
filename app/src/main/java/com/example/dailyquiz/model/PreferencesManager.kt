package com.example.dailyquiz.model

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PreferencesManager @Inject constructor(@ApplicationContext context: Context) {

    val prefs: SharedPreferences =
        context.getSharedPreferences("quiz_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_QUIZ_COUNT = "quiz_count"
    }

    fun updatedQuizCount(): Int  {
        val count = getQuizCount() + 1
        prefs.edit {
            putInt(KEY_QUIZ_COUNT, count)
        }
        return count
    }

    fun getQuizCount(): Int = prefs.getInt(KEY_QUIZ_COUNT, 0)
}