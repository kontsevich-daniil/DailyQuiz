package com.example.dailyquiz.designSystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailyquiz.API.Data.QuestionData
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.components.SelectedAnswer
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import kotlinx.collections.immutable.ImmutableList

@Composable
fun QuestionPanel(
    question: String,
    currentQuestion: Int,
    allQuestions: Int,
    answers: List<String>,
    selectedAnswer: Int,
    onClickNextQuestion: () -> Unit,
    onClickAnswer: (Int) -> Unit,
    buttonNextState: Boolean,
) {
    Column(
        modifier = Modifier
            .width(340.dp)
            .height(548.dp)
            .clip(RoundedCornerShape(45.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .padding(top = 5.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "${stringResource(R.string.question)} $currentQuestion ${stringResource(R.string.from)} $allQuestions",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondaryContainer,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = question,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 19.sp,
                lineHeight = 25.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(25.dp))
            AnswersBlock(
                answers = answers,
                selectedAnswer = selectedAnswer,
                onClickAnswer = { onClickAnswer(it) }
            )
        }

        Box(
            modifier = Modifier
                .padding(top = 15.dp, bottom = 5.dp)
        ) {
            PrimaryButton(
                text = stringResource(R.string.next),
                onClick = onClickNextQuestion,
                buttonNextState
            )
        }
    }
}

@Composable
fun AnswersBlock(
    answers: List<String>,
    selectedAnswer: Int,
    onClickAnswer: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        answers.forEachIndexed { index, answer ->
            if (index == selectedAnswer) {
                SelectedAnswer(
                    text = answer,
                    onClick = { onClickAnswer(index) },
                )
            } else {
                BaseAnswer(
                    text = answer,
                    onClick = { onClickAnswer(index) },
                )
            }
        }
    }
}

@Composable
fun QuestionResult(
    question: String,
    currentQuestion: Int,
    allQuestions: Int,
    isRight: Boolean
) {
    Column(
        modifier = Modifier
            .width(340.dp)
            .height(430.dp)
            .clip(RoundedCornerShape(45.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .padding(top = 5.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 5.dp, end = 5.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "${stringResource(R.string.question)} $currentQuestion ${stringResource(R.string.from)} $allQuestions",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                )
                Icon(

                    imageVector =
                        if (isRight) {
                            ImageVector.vectorResource(R.drawable.radio_button_right)
                        } else {
                            ImageVector.vectorResource(R.drawable.radio_button_wrong)
                        },
                    contentDescription = "copy",
                    tint = Color.Unspecified,
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = question,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 19.sp,
                lineHeight = 25.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(25.dp))
            //AnswersBlock(emptyList<String>() as ImmutableList<String>)
        }
    }
}


@PreviewLightDark
@Composable
fun QuestionPanelPreview() {
    DailyQuizTheme {
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            QuestionPanel(
                question = "Как переводится слово «apple»?",
                currentQuestion = 1,
                allQuestions = 5,
                answers = List<String>(4) { "sdsd" },
                2,
                {},
                {},
                false
            )
            /*QuestionResult(
                question = "Как переводится слово «apple»?",
                currentQuestion = "1",
                allQuestions = "5",
                true
            )*/
        }
    }
}