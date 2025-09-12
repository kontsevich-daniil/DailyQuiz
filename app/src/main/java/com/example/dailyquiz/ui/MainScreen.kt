package com.example.dailyquiz.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.components.HistoryButton
import com.example.dailyquiz.designSystem.components.StartGamePanel
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.navigation.Screen

@Composable
fun MainScreen(
    navController: NavController,
    onClickStartQuiz: () -> Unit
) {
    Scaffold(
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround,
        ) {
            HistoryButton {
                navController.navigate(Screen.HistoryScreen.route)
            }
            Column(
                modifier = Modifier
                    .height(320.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(40.dp)
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.logo_icon),
                    contentDescription = "logo_icon",
                    tint = Color.Unspecified,
                )
                StartGamePanel(
                    onClickStartQuiz = onClickStartQuiz,
                    enabledButton = true
                    )
            }
            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}