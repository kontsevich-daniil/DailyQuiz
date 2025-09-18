package com.example.dailyquiz.di

import com.example.dailyquiz.model.DailyQuizDB
import com.example.dailyquiz.repository.MainScreenRepo
import com.example.dailyquiz.repository.impl.MainScreenRepoImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideMainPasswordsRepository(db: DailyQuizDB): MainScreenRepo {
        return MainScreenRepoImpl(db)
    }
}