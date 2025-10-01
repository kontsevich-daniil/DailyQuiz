package com.example.dailyquiz.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.components.QuestionPanel
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.root.MainViewModel

@Composable
fun QuizScreen(
    viewModel: MainViewModel,
    onBackScreen: () -> Unit,
) {
    val question = viewModel.currentQuestion.collectAsState()

    Scaffold(
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            HeaderScreenBlock(onBackScreen = onBackScreen)
            Spacer(modifier = Modifier.height(10.dp))
            Column(
                modifier = Modifier
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuestionPanel(
                    question = question.value.question,
                    currentQuestion = viewModel.currentCountQuestion.intValue,
                    allQuestions = viewModel.limit,
                    answers = viewModel.answers.collectAsState().value,
                    selectedAnswer = viewModel.selectedNumberAnswer.intValue,
                    onClickNextQuestion = { viewModel.nextQuestion() },
                    onClickAnswer = { index: Int, answer: String -> viewModel.selectAnswer(index, answer)
                    },
                    buttonNextState = viewModel.nextButtonState.value
                )
                Text(
                    text = stringResource(R.string.no_back_question),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 10.sp,
                )
            }
        }
    }
}

@Composable
private fun HeaderScreenBlock(
    onBackScreen: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(30.dp),
    ) {
        IconButton(
            onClick = onBackScreen,
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.left_icon),
                contentDescription = "left_icon",
                tint = Color.Unspecified,
            )
        }
        Icon(
            modifier = Modifier
                .height(100.dp)
                .width(200.dp),
            imageVector = ImageVector.vectorResource(R.drawable.logo_icon),
            contentDescription = "logo_icon",
            tint = Color.Unspecified,
        )
    }
}


@PreviewLightDark
@Composable
fun QuizScreenPreview() {
    DailyQuizTheme {
        var mainViewModel = hiltViewModel<MainViewModel>()
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            QuizScreen(
                viewModel = mainViewModel,
                onBackScreen = {},
            )
        }
    }
}