package com.example.dailyquiz.di

import android.content.Context
import androidx.room.Room
import com.example.dailyquiz.API.QuizController
import com.example.dailyquiz.API.QuizService
import com.example.dailyquiz.model.DailyQuizDB
import com.example.dailyquiz.model.PreferencesManager
import com.example.dailyquiz.repository.MainScreenRepo
import com.example.dailyquiz.repository.QuizHistoryRepo
import com.example.dailyquiz.repository.impl.MainScreenRepoImpl
import com.example.dailyquiz.repository.impl.QuizHistoryRepoImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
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
    fun provideRetrofit(baseUrl: String): QuizService =
        Retrofit.Builder()
            .baseUrl(baseUrl) // API
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(QuizService::class.java)

    @Provides
    @Singleton
    fun providePreferencesManager(@ApplicationContext context: Context): PreferencesManager {
        return PreferencesManager(context)
    }

    @Provides
    @Singleton
    fun provideMainRemoteData(quizService: QuizService): QuizController = QuizController(quizService)

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext appContext: Context): DailyQuizDB {
        return Room
            .databaseBuilder(appContext, DailyQuizDB::class.java , "DailyQuizDB")
            .build()
    }

    @Provides
    @Singleton
    fun provideMainQuizRepository(db: DailyQuizDB): MainScreenRepo {
        return MainScreenRepoImpl(db)
    }

    @Provides
    fun provideQuizSaveRepository(db: DailyQuizDB): QuizHistoryRepo {
        return QuizHistoryRepoImpl(db)
    }
}