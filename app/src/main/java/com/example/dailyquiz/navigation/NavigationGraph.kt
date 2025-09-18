package com.example.dailyquiz.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.dailyquiz.root.MainViewModel
import com.example.dailyquiz.ui.HistoryScreen
import com.example.dailyquiz.ui.MainScreen
import com.example.dailyquiz.ui.QuizDetailScreen
import com.example.dailyquiz.ui.QuizScreen

@Composable
fun NavigationGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = Screen.HomeScreen.route
    ) {

        composable(Screen.HomeScreen.route) {
            val mainViewModel: MainViewModel = hiltViewModel()

            LaunchedEffect(mainViewModel.isSuccess.value) {
                if (mainViewModel.isSuccess.value) {
                    navController.navigate(Screen.QuizScreen.route) {
                        popUpTo(Screen.HomeScreen.route) { inclusive = true }
                    }
                }
            }

            MainScreen(
                navController = navController,
            )
        }

        composable(Screen.HistoryScreen.route) {
            HistoryScreen(
                onClickStartQuiz = {
                    navController.navigate(Screen.QuizScreen.route)
                }
            )
        }

        composable(Screen.QuizScreen.route) {
            QuizScreen(
                onBackScreen = {
                    navController.navigate(Screen.HomeScreen.route)
                },
                onClickNextQuestion = {

                }
            )
        }

        composable(
            Screen.QuizDetail.route,
            arguments = listOf(
                navArgument("quizId") {
                    type = NavType.LongType
                    nullable = false
                }
            )
        )
        {
            it.arguments?.getLong("quizId")?.let {
                QuizDetailScreen(
                    idQuizRecord = it,
                    onBackScreen = { navController.navigateUp() }
                )
            }
        }


    }
}




