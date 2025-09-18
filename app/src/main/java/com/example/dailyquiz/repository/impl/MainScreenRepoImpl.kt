package com.example.dailyquiz.repository.impl

import com.example.dailyquiz.model.DailyQuizDB
import com.example.dailyquiz.repository.MainScreenRepo

class MainScreenRepoImpl(db: DailyQuizDB): MainScreenRepo {
    val passwordDao = db.getQuizHistoryDao()

}