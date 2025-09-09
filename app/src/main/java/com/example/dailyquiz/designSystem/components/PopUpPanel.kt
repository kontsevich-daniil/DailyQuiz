import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.dailyquiz.R
import com.example.dailyquiz.designSystem.components.PrimaryButton
import com.example.dailyquiz.designSystem.theme.DailyQuizTheme

@Composable
fun TimeOverDialog(
    onClick: () -> Unit
) {
    Dialog(onDismissRequest = onClick) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(40.dp),
            color = MaterialTheme.colorScheme.primary,
        ) {
            Column(
                modifier = Modifier
                    .padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.time_over_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = stringResource(R.string.time_over_description),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.tertiary,
                    fontSize = 15.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .padding(top = 15.dp, bottom = 10.dp)
                        .padding(start = 10.dp, end = 10.dp)
                ) {
                    PrimaryButton(
                        text = stringResource(R.string.start_over),
                        onClick = { }
                    )
                }
            }
        }
    }
}

@Composable
fun QuizHistoryDialog(
    onClick: () -> Unit
) {
    Dialog(onDismissRequest = onClick) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(40.dp),
            color = MaterialTheme.colorScheme.primary,
        ) {
            Column(
                modifier = Modifier
                    .padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = stringResource(R.string.no_history_description),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.tertiary,
                    fontSize = 18.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .padding(top = 15.dp, bottom = 5.dp)
                        .padding(start = 10.dp, end = 10.dp)
                ) {
                    PrimaryButton(
                        text = stringResource(R.string.start_quiz),
                        onClick = { }
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun CenteredErrorDialogPreview() {
    DailyQuizTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            TimeOverDialog (
                onClick = {}
            )
        }
    }
}