package com.example.dailyquiz.designSystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme

@Composable
fun QuizHistoryCard(
    idQuiz: Long,
    nameQuiz: String,
    timeQuiz: String,
    dateQuiz: String,
    currentStar: Int,
    onClickQuiz: (Long) -> Unit,
) {
    Box(
        modifier = Modifier
            .width(340.dp)
            .height(120.dp)
            .clip(RoundedCornerShape(35.dp))
            .clickable { onClickQuiz(idQuiz) }
    ) {
        Column(
            modifier = Modifier
                .width(340.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(35.dp))
                .background(MaterialTheme.colorScheme.primary)
                .padding(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        modifier = Modifier
                            .weight(3f),
                        text = nameQuiz,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        fontSize = 25.sp,
                        textAlign = TextAlign.Left,
                        fontWeight = FontWeight.Bold,
                    )
                    Box(
                        modifier = Modifier
                            .height(20.dp)
                            .weight(2f),
                    ) {
                        Stars(currentStar)
                    }
                }
                Spacer(modifier = Modifier.height(5.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = dateQuiz,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = timeQuiz,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
fun QuizHistoryCardPreview() {
    DailyQuizTheme {
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            QuizHistoryCard(
                idQuiz = 0,
                nameQuiz = "Quiz 1",
                dateQuiz = "7 июля",
                timeQuiz = "12:03",
                currentStar = 2,
                onClickQuiz = {}
            )
        }
    }
}