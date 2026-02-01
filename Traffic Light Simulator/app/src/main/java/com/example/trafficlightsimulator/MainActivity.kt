package com.example.trafficlightsimulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

enum class Light { Red, Yellow, Green }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TrafficLightScreen()
            }
        }
    }
}

@Composable
fun TrafficLightScreen() {
    var state by remember { mutableStateOf(Light.Red) }

    // Corre una vez y luego se queda ciclando
    LaunchedEffect(Unit) {
        while (isActive) {
            state = Light.Red
            delay(2000)
            state = Light.Green
            delay(2000)
            state = Light.Yellow
            delay(1000)
        }
    }

    Scaffold (
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                Text(
                    text = "Lizardo Gonzalez --24000682",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    ){ padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Traffic Light")

            Spacer(Modifier.height(18.dp))

            LightCircle(isOn = state == Light.Red, onColor = Color.Red)
            Spacer(Modifier.height(12.dp))
            LightCircle(isOn = state == Light.Yellow, onColor = Color.Yellow)
            Spacer(Modifier.height(12.dp))
            LightCircle(isOn = state == Light.Green, onColor = Color.Green)
        }
    }
}

@Composable
fun LightCircle(isOn: Boolean, onColor: Color) {
    val color = if (isOn) onColor else Color.Gray

    Box(
        modifier = Modifier
            .size(90.dp)
            .clip(CircleShape)
            .background(color)
    )
}
