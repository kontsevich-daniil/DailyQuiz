package com.example.dailyquiz.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.dailyquiz.ui.ResultScreen

@Composable
fun NavigationGraph(
    navController: NavHostController,
    mainViewModel: MainViewModel,
) {
    NavHost(
        navController = navController,
        startDestination = Screen.HomeScreen.route
    ) {

        composable(Screen.HomeScreen.route) {
            LaunchedEffect(mainViewModel.isSuccess.value) {
                if (mainViewModel.isSuccess.value) {
                    navController.navigate(Screen.QuizScreen.route) {
                        popUpTo(Screen.HomeScreen.route) { inclusive = true }
                    }
                    mainViewModel.resetRequest()
                }
            }

            MainScreen(
                viewModel = mainViewModel,
                navController = navController,
            )
        }

        composable(Screen.HistoryScreen.route) {
            HistoryScreen(
                onClickStartQuiz = {
                    navController.navigate(Screen.HomeScreen.route)
                },
                onClickHistoryQuiz = { id: Long ->
                    navController.navigate(
                        Screen.QuizDetail.createRoute(
                            id
                        )
                    )
                },
                onBackScreen = { navController.navigateUp() }
            )
        }

        composable(Screen.QuizScreen.route) {
            LaunchedEffect(mainViewModel.isEndQuiz.value) {
                if (mainViewModel.isEndQuiz.value) {
                    navController.navigate(
                        Screen.ResultScreen.createRoute(
                            mainViewModel.correctAnswerCount.intValue
                        )
                    )
                    mainViewModel.saveQuiz()
                    mainViewModel.resetState()
                }
            }

            QuizScreen(
                viewModel = mainViewModel,
                onBackScreen = {
                    navController.navigate(Screen.HomeScreen.route)
                }
            )
        }

        composable(
            Screen.ResultScreen.route,
            arguments = listOf(
                navArgument("starsCount") {
                    type = NavType.IntType
                    nullable = false
                }
            )
        ) {
            it.arguments?.getInt("starsCount")?.let {
                ResultScreen(
                    starCount = it,
                    onClickMainScreen = {
                        navController.navigate(Screen.HomeScreen.route)
                    }
                )
            }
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




