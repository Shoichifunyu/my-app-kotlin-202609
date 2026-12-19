package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableStateOf


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class Study(
    val id: Int,
    val title: String,
    val progress: Int,
    val questionCount: Int,
    val studyHours: Int,
    val targetDate: String,
    val plannedProgress: Int
)

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var studies by remember {
        mutableStateOf(
            listOf(
                Study(
                    id = 1,
                    title = "AWS SAA",
                    progress = 65,
                    studyHours = 32,
                    questionCount = 420,
                    targetDate = "2026/9/30",
                    plannedProgress = 10
                ),
                Study(
                    id = 2,
                    title = "AWS DEA",
                    progress = 65,
                    studyHours = 32,
                    questionCount = 420,
                    targetDate = "2026/9/30",
                    plannedProgress = 10

                ),
                Study(
                    id = 3,
                    title = "応用情報技術者",
                    progress = 65,
                    studyHours = 32,
                    questionCount = 420,
                    targetDate = "2026/9/30",
                    plannedProgress = 10
                )
            )
        )
    }
    LazyColumn (
        modifier = modifier.padding(16.dp)
    ) {
        item {
            Text(
                text = "Study Dashboard",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        items(studies) { study ->
            StudyCard(
                study = study,
                onAddClick = {
                    studies = studies.map { item ->
                        if (item.id == study.id) {
                            item.copy(
                                studyHours = item.studyHours + 1
                            )
                        } else {
                            item
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun StudyCard(
    study: Study,
    onAddClick: () -> Unit
) {
    Card {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            ProgressRow(
                label = "進捗(%)",
                progress = study.progress
            )

            ActionButton(
                text = "-1",
                enabled = study.progress > 0,
                onClick = { onAddClick() }
            )

            ActionButton(
                text = "+1",
                enabled = study.progress < 100,
                onClick = { onAddClick() }
            )

            Spacer(modifier = Modifier.height(12.dp))

            ProgressRow(
                label = "計画",
                progress = study.plannedProgress
            )

            InfoRow(
                label = "学習時間",
                value = "${study.studyHours}時間"
            )

            ActionButton(
                text = "+1",
                enabled = true,
                onClick = { onAddClick() }
            )

            InfoRow(
                label = "問題数",
                value = "${study.questionCount}問"
            )

            InfoRow(
                label = "合格目標日",
                value = study.targetDate
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(text = label)

        Spacer(
            modifier = Modifier.weight(1f)
        )

        Text(text = value)

    }
}

@Composable
fun ProgressRow(
    label: String,
    progress: Int
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = label)

            Spacer(modifier = Modifier.weight(1f))

            Text(text = "$progress%")
        }

        Spacer(Modifier.height(4.dp))

        LinearProgressIndicator(
            progress = { progress / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
        )
    }
}

@Composable
fun ActionButton(
    text: String,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled
    ) {
        Text(text)
    }
}