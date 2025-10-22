package com.example.dailyquiz.ui

import QuizHistoryPanel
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.components.QuizHistoryCard
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.viewModel.HistoryViewModel

@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = hiltViewModel(),
    onClickStartQuiz: () -> Unit,
    onClickHistoryQuiz: (Long) -> Unit,
    onBackScreen: () -> Unit
) {
    val allQuiz = viewModel.allQuiz.collectAsState()
    val quizLazyColumnState = rememberLazyListState()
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
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(70.dp),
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
                Text(
                    text = stringResource(R.string.history),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(modifier = Modifier.height(40.dp))
            if (allQuiz.value.isNotEmpty()) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    state = quizLazyColumnState,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(allQuiz.value.size) { item ->
                        var quiz = allQuiz.value[item]
                        QuizHistoryCard(
                            idQuiz = quiz.id,
                            nameQuiz = quiz.quizName,
                            timeQuiz = quiz.getTime(),
                            dateQuiz = quiz.getDate(),
                            currentStar = quiz.stars,
                            onClickQuiz = onClickHistoryQuiz
                        )
                    }
                    item {
                        Spacer(modifier = Modifier.height(44.dp))
                    }
                }
            } else {
                EmptyHistory(onClickStartQuiz)
            }
        }
    }
}

@Composable
fun EmptyHistory(
    onClickStartQuiz: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        QuizHistoryPanel(
            onClick = onClickStartQuiz
        )
        Icon(
            modifier = Modifier
                .height(250.dp)
                .width(200.dp),
            imageVector = ImageVector.vectorResource(R.drawable.logo_icon),
            contentDescription = "logo_icon",
            tint = Color.Unspecified,
        )
    }
}

@PreviewLightDark
@Composable
fun HistoryScreenPreview() {
    //var historyViewModel = hiltViewModel<HistoryViewModel>()
    DailyQuizTheme {
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            HistoryScreen(
                //viewModel = historyViewModel
                onClickStartQuiz = {},
                onClickHistoryQuiz = {},
                onBackScreen = {}
            )
        }
    }
}