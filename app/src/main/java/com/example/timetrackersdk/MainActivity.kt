package com.example.timetrackersdk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.timetrackersdk.ui.theme.TimeTrackerSDKTheme
import com.example.timetracker.TimeTracker //  import SDK tim

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TimeTrackerSDKTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                ) { innerPadding ->
                    TestTimeTrackerUI(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TestTimeTrackerUI(modifier: Modifier = Modifier) {
    var status by remember { mutableStateOf("Chưa bắt đầu") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "⏱ Demo TimeTracker SDK", style = MaterialTheme.typography.titleLarge)
        Text(text = "Trạng thái: $status")

        Button(onClick = {
            TimeTracker.start("demo_task")
            status = "Đang chạy..."
        }) {
            Text("Start")
        }

        Button(onClick = {
            TimeTracker.stop("demo_task")
            val elapsed = TimeTracker.getDuration("demo_task") ?: 0L
            status = "Hoàn thành sau ${elapsed}ms"
        }) {
            Text("Stop")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TimeTrackerSDKTheme {
        TestTimeTrackerUI()
    }
}
