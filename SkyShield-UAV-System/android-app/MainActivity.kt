
package com.skyshield.uav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UAVDashboard()
        }
    }
}

@Composable
fun UAVDashboard() {
    // Simulated state for Mechanical Engineering metrics
    var altitude by remember { mutableStateOf(125.5f) }
    var motorTemp by remember { mutableStateOf(42.0f) }
    var securityActive by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("SkyShield: System Monitor", style = MaterialTheme.typography.headlineMedium)
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

        
        TelemetryCard(label = "Current Altitude", value = "${altitude}m", Color.Blue)
        Spacer(modifier = Modifier.height(16.dp))
        
        // Dynamic color for temperature (Engineering Alert)
        val tempColor = if (motorTemp > 75) Color.Red else Color.Green
        TelemetryCard(label = "Motor Temperature", value = "${motorTemp}°C", tempColor)

        Spacer(modifier = Modifier.height(30.dp))

        
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.DarkGray)) {
            Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("AES-256 Encryption Status", color = Color.White)
                Switch(checked = securityActive, onCheckedChange = { securityActive = it })
            }
        }
    }
}

@Composable
fun TelemetryCard(label: String, value: String, color: Color) {
    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(4.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(label, style = MaterialTheme.typography.labelLarge)
            Text(value, style = MaterialTheme.typography.displaySmall, color = color)
        }
    }
}