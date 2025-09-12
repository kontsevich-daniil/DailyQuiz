package com.example.dailyquiz.designSystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme
import com.example.dailyquiz.designSystem.theme.error_color

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean
) {
    Button(
        modifier = Modifier
            .width(280.dp)
            .height(50.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.background,
            disabledContainerColor = MaterialTheme.colorScheme.onPrimaryContainer,
            disabledContentColor = MaterialTheme.colorScheme.primary,
        ),
        enabled = enabled,
        onClick = onClick
    ) {
        Text(
            text = text.uppercase(),
            color = MaterialTheme.colorScheme.primary,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
fun HistoryButton(
    onClick: () -> Unit,
){
    Button(
        modifier = Modifier
            .width(120.dp)
            .height(45.dp),
        contentPadding = PaddingValues(start = 15.dp, end = 15.dp),
        shape = RoundedCornerShape(40.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .height(20.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.history),
                color = MaterialTheme.colorScheme.background,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
            )
            Icon(

                imageVector = ImageVector.vectorResource(R.drawable.history_icon),
                contentDescription = stringResource(R.string.history),
                tint = Color.Unspecified,
            )
        }
    }
}

@Composable
fun DeleteButton(
    onClick: () -> Unit,
){
    Button(
        modifier = Modifier
            .width(250.dp)
            .height(45.dp),
        contentPadding = PaddingValues(start = 12.dp, end = 15.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.delete),
                color = error_color,
                fontSize = 15.sp,
            )
            Icon(

                imageVector = ImageVector.vectorResource(R.drawable.trash_icon),
                contentDescription = stringResource(R.string.history),
                tint = Color.Unspecified,
            )
        }
    }
}

@PreviewLightDark
@Composable
fun ButtonsPreview() {
    DailyQuizTheme {
        Column {

            PrimaryButton(
                text = "Next",
                onClick = {},
                false
            )
            Spacer(modifier = Modifier.height(10.dp))
            HistoryButton (
                onClick = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            DeleteButton (
                onClick = {}
            )
        }
    }
}