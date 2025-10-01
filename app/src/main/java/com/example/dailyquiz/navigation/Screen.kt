package com.example.dailyquiz.navigation

sealed class Screen(val route: String) {
    object HomeScreen: Screen("home_screen")
    object HistoryScreen : Screen("history_screen")
    object QuizScreen: Screen("quiz_screen")
    object QuizDetail : Screen("quiz_detail/{quizId}") {
        fun createRoute(quizId: Long) = "quiz_detail/$quizId"
    }
    object ResultScreen : Screen("result_screen/{starsCount}") {
        fun createRoute(starsCount: Int) = "result_screen/$starsCount"
    }

}