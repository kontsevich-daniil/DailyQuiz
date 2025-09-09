package com.example.dailyquiz.designSystem.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme

class AnswerOption {

    @Composable
    fun RectangleButton(
        text: String,
        onClick: () -> Unit,
        paddingValues: PaddingValues = PaddingValues(0.dp)
    ) {

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(0.dp),
            onClick = onClick
        ) {
            Text(
                text = text,
                color = MaterialTheme.colorScheme.inversePrimary,
                fontSize = 18.sp,
            )
        }
    }

    @PreviewLightDark
    @Composable
    fun ButtonsPreview(){
        DailyQuizTheme {
            Column {
                RectangleButton(
                    stringResource(R.string.app_name),
                    paddingValues = PaddingValues(20.dp),
                    onClick = {}
                )
            }
        }
    }
}