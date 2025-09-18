package com.example.dailyquiz.designSystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.designSystem.theme.error_color
import com.example.dailyquiz.designSystem.theme.success_color

@Composable
fun BaseAnswer(
    text: String,
    onClick: () -> Unit,
    backgroundColor: Color = MaterialTheme.colorScheme.primaryContainer,
    textColor: Color = MaterialTheme.colorScheme.tertiary,
    borderColor: Color = Color.Transparent,
    iconImage: ImageVector = ImageVector.vectorResource(R.drawable.radio_button_default),
) {
    Button(
        modifier = Modifier
            .width(280.dp)
            .height(50.dp),
        shape = RoundedCornerShape(16.dp),
        contentPadding = PaddingValues(start = 15.dp),
        border = BorderStroke(width = 1.dp, borderColor),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            disabledContainerColor = backgroundColor
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = Modifier
                    .padding(end = 18.dp),
                imageVector = iconImage,
                contentDescription = "copy",
                tint = Color.Unspecified,
            )
            Text(
                text = text,
                color = textColor,
                fontSize = 15.sp,
            )
        }
    }
}

@Composable
fun SelectedAnswer(
    text: String,
    onClick: () -> Unit,
){
    BaseAnswer(
        text,
        onClick,
        Color.Transparent,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.secondary,
        ImageVector.vectorResource(R.drawable.radio_button_selected),
    )
}

@Composable
fun SuccessAnswer(
    text: String,
    onClick: () -> Unit,
){
    BaseAnswer(
        text,
        onClick,
        Color.Transparent,
        success_color,
        success_color,
        ImageVector.vectorResource(R.drawable.radio_button_right),
    )
}

@Composable
fun WrongAnswer(
    text: String,
    onClick: () -> Unit,
){
    BaseAnswer(
        text,
        onClick,
        Color.Transparent,
        error_color,
        error_color,
        ImageVector.vectorResource(R.drawable.radio_button_wrong),
    )
}

@PreviewLightDark
@Composable
fun AnswerPreview() {
    DailyQuizTheme {
        Column {
            BaseAnswer(
                stringResource(R.string.app_name),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            SelectedAnswer(
                stringResource(R.string.app_name),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            SuccessAnswer(
                stringResource(R.string.app_name),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            WrongAnswer (
                stringResource(R.string.app_name),
                onClick = {}
            )
        }
    }
}