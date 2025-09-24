package com.example.dailyquiz.di

import com.example.dailyquiz.API.QuizController
import com.example.dailyquiz.API.QuizService
import com.example.dailyquiz.model.DailyQuizDB
import com.example.dailyquiz.repository.MainScreenRepo
import com.example.dailyquiz.repository.impl.MainScreenRepoImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun baseUrl() = "https://opentdb.com/"

    @Provides
    @Singleton
    fun provideMainPasswordsRepository(db: DailyQuizDB): MainScreenRepo {
        return MainScreenRepoImpl(db)
    }

    @Provides
    @Singleton
    fun provideRetrofit(baseUrl: String): QuizService =
        Retrofit.Builder()
            .baseUrl(baseUrl) // API
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(QuizService::class.java)

    @Provides
    @Singleton
    fun provideMainRemoteData(quizService: QuizService): QuizController = QuizController(quizService)
}