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
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme

@Composable
fun ResultPanel(
    titleText: String,
    descriptionText: String,
    currentStar: Int,
    onClick: () -> Unit,
){
    Column(
        modifier = Modifier
            .width(340.dp)
            .height(360.dp)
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
            StarsBlock(currentStar)
            Spacer(modifier = Modifier.height(25.dp))
            TextBlock(titleText, descriptionText)
            Spacer(modifier = Modifier.height(25.dp))
        }

        Box(
            modifier = Modifier
                .padding(top = 15.dp, bottom = 5.dp)
        ) {
            PrimaryButton(
                text = stringResource(R.string.next),
                onClick = onClick,
                true
            )
        }
    }
}

@Composable
fun StarsBlock(
    currentStar: Int,
) {
    Stars(currentStar)
    Spacer(modifier = Modifier.height(20.dp))

    Text(
        text = "$currentStar ${stringResource(R.string.from)} 5",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.tertiaryContainer,
        fontSize = 16.sp,
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold,
    )
}

@Composable
fun Stars(
    currentStar: Int,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        for (i in 1..currentStar) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.star_yellow),
                contentDescription = "copy",
                tint = Color.Unspecified,
            )
        }

        for (i in 1..5 - currentStar) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.star_grey),
                contentDescription = "copy",
                tint = Color.Unspecified,
            )
        }
    }
}


@Composable
fun TextBlock(
    titleText: String,
    descriptionText: String,
){
    Text(
        text = titleText,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.tertiary,
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold,
    )
    Spacer(modifier = Modifier.height(10.dp))
    Text(
        text = descriptionText,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.tertiary,
        fontSize = 15.sp,
        lineHeight = 18.sp,
        textAlign = TextAlign.Center
    )
}

@PreviewLightDark
@Composable
fun ResultPanelPreview() {
    DailyQuizTheme {
        Column(
            modifier = Modifier
                .background(Color.Transparent)
        ) {
            ResultPanel(
                titleText = "Почти идеально!",
                descriptionText = "4/5— очень близко к совершенству. Ещё один шаг!",
                currentStar = 4,
                {}
            )
        }
    }
}