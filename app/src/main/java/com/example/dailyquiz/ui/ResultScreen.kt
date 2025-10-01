package com.example.dailyquiz.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.components.ResultPanel
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.viewModel.ResultViewModel

@Composable
fun ResultScreen(
    viewModel: ResultViewModel = hiltViewModel(),
    starCount: Int,
    onClickMainScreen: () -> Unit
) {
    viewModel.setStars(starCount)
    Scaffold(
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                text = stringResource(R.string.result),
                color = MaterialTheme.colorScheme.primary,
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(40.dp))
            ResultPanel(
                titleText = viewModel.label.value,
                descriptionText = viewModel.description.value,
                currentStar = viewModel.currentStars.intValue,
                onClick = onClickMainScreen
            )
        }
    }
}


@PreviewLightDark
@Composable
fun ResultScreenPreview() {
    DailyQuizTheme {
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            ResultScreen(
                starCount = 0,
                onClickMainScreen = {}
            )

        }
    }
}