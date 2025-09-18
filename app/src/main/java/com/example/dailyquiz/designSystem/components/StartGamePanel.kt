package com.example.dailyquiz.designSystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme

@Composable
fun StartGamePanel(
    onClickStartQuiz: () -> Unit,
    enabledButton: Boolean
){
    Column(
        modifier = Modifier
            .width(340.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(45.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = stringResource(R.string.welcome),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.tertiary,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(25.dp))
        }

        Box(
            modifier = Modifier
                .padding(top = 5.dp, bottom = 5.dp)
        ) {
            PrimaryButton(
                text = stringResource(R.string.start_quiz),
                onClick = onClickStartQuiz,
                enabled = enabledButton
            )
        }

    }
}

@PreviewLightDark
@Composable
fun StartGamePreview() {
    DailyQuizTheme {
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            StartGamePanel(
                enabledButton = true,
                onClickStartQuiz = {}
                )
        }
    }
}