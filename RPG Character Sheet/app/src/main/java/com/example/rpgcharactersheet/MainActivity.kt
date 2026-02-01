package com.example.rpgcharactersheet


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.graphics.Color


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CharacterSheetScreen()
            }
        }
    }
}

@Composable
fun CharacterSheetScreen() {
    val scope = rememberCoroutineScope()

    var vit by remember { mutableIntStateOf(10) }
    var dex by remember { mutableIntStateOf(10) }
    var wis by remember { mutableIntStateOf(10) }

    var rollingStat by remember { mutableStateOf<String?>(null) } // para bloquear solo 1 botón mientras anima

    fun rollAnimated(onValue: (Int) -> Unit, statName: String) {
        scope.launch {
            rollingStat = statName
            repeat(12) {
                onValue((1..20).random())
                delay(70) // NO bloquea UI
            }
            rollingStat = null
        }
    }

    val total = vit + dex + wis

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
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("RPG Character Sheet", style = MaterialTheme.typography.headlineMedium)

            StatRow(
                label = "Vitality",
                value = vit,
                enabled = rollingStat == null || rollingStat == "Vitality",
                onRoll = { rollAnimated(onValue = { vit = it }, statName = "Vitality") }
            )

            StatRow(
                label = "Dexterity",
                value = dex,
                enabled = rollingStat == null || rollingStat == "Dexterity",
                onRoll = { rollAnimated(onValue = { dex = it }, statName = "Dexterity") }
            )

            StatRow(
                label = "Wisdom",
                value = wis,
                enabled = rollingStat == null || rollingStat == "Wisdom",
                onRoll = { rollAnimated(onValue = { wis = it }, statName = "Wisdom") }
            )


            Text("Total: $total", style = MaterialTheme.typography.headlineSmall)

            // Feedback
            when {
                total < 30 -> Text("Re-roll recommended!", color = Color.Red, style = MaterialTheme.typography.bodyLarge)
                total >= 50 -> Text("Godlike!",color = Color(0xFF2E7D32), style = MaterialTheme.typography.bodyLarge)
                else -> Text("Decent build.", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
fun StatRow(
    label: String,
    value: Int,
    enabled: Boolean,
    onRoll: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, style = MaterialTheme.typography.titleMedium)

            Text(
                value.toString(),
                style = MaterialTheme.typography.titleLarge
            )

            Button(
                onClick = onRoll,
                enabled = enabled
            ) {
                Text("Roll")
            }
        }
    }
}
