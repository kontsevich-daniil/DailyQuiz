package com.example.dailyquiz.root

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.rememberNavController
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.navigation.NavigationGraph
import com.example.dailyquiz.navigation.Screen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyQuizTheme {
                //val viewModel: MainViewModel = hiltViewModel()
                val navController = rememberNavController()
                LaunchedEffect(true) {
                    navController.navigate(Screen.HomeScreen.route){
                        popUpTo(navController.graph.startDestinationId) { inclusive = true; saveState = false }
                        launchSingleTop = true
                        restoreState = false
                    }
                }

                NavigationGraph(
                    navController = navController,
                )
            }
        }
    }
}