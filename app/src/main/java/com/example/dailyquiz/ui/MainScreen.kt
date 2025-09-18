package com.example.dailyquiz.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.components.HistoryButton
import com.example.dailyquiz.designSystem.components.StartGamePanel
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.navigation.Screen
import com.example.dailyquiz.root.MainViewModel

@Composable
fun MainScreen(
    viewModel: MainViewModel = hiltViewModel(),
    navController: NavController,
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
                    .height(520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(50.dp)
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.logo_icon),
                    contentDescription = "logo_icon",
                    tint = Color.Unspecified,
                )
                if (viewModel.loading.value) {
                    LoadingBlock()
                } else {
                    StartBlock(viewModel)
                }
            }
        }
    }
}

@Composable
private fun StartBlock(
    viewModel: MainViewModel
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StartGamePanel(
            onClickStartQuiz = {
                viewModel.loadingQuiz()
            },
            enabledButton = true
        )
        if (viewModel.failedRequest.value) {
            Text(
                text = stringResource(R.string.bad_request),
                color = MaterialTheme.colorScheme.primary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Composable
private fun LoadingBlock() {
    val infiniteTransition = rememberInfiniteTransition()
    val rotationAngle = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    ).value
    Column(
        modifier = Modifier
            .height(250.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            modifier = Modifier
                .rotate(rotationAngle),
            painter = painterResource(id = R.drawable.loader_icon),
            contentDescription = null
        )
    }
}

@PreviewLightDark
@Composable
fun MainScreenPreview() {
    DailyQuizTheme {
        var mainViewModel = hiltViewModel<MainViewModel>()
        var navController = rememberNavController()
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            MainScreen(
                viewModel = mainViewModel,
                navController = navController,
            )
        }
    }
}