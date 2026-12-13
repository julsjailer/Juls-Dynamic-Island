package com.juls.dynamicisland

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryFull
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DeepBackground = Color(0xFF070B16)
private val Panel = Color(0xFF111B2B)
private val Accent = Color(0xFF36D9F5)
private val Muted = Color(0xFF9BAAC0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = DeepBackground,
                surface = Panel,
                primary = Accent
            )) {
                IslandHome()
            }
        }
    }
}

@Composable
private fun IslandHome() {
    var expanded by remember { mutableStateOf(false) }
    var playing by remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = DeepBackground) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("JULS", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                    Text("Dynamic Island", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                }
                Box(
                    modifier = Modifier.background(Color(0xFF12313B), CircleShape).padding(horizontal = 12.dp, vertical = 7.dp)
                ) {
                    Text("PREVIEW", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(Modifier.height(34.dp))

            Card(
                modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Black)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(42.dp).background(Color(0xFF17283A), RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.MusicNote, contentDescription = null, tint = Accent)
                        }
                        Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                            Text("Tu actividad", color = Color.White, fontWeight = FontWeight.SemiBold)
                            Text(if (playing) "Reproducción de demostración" else "Toca para expandir", color = Muted, fontSize = 12.sp)
                        }
                        Text(if (expanded) "−" else "+", color = Accent, fontSize = 24.sp)
                    }
                    if (expanded) {
                        Spacer(Modifier.height(18.dp))
                        Text("Vista previa multimedia", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("La integración con el reproductor del teléfono llegará en una próxima fase.", color = Muted, fontSize = 12.sp)
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Demo de controles", color = Muted, fontSize = 12.sp, modifier = Modifier.weight(1f))
                            IconButton(onClick = { playing = !playing }) {
                                Icon(if (playing) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = if (playing) "Pausar demo" else "Reproducir demo",
                                    tint = Accent)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(28.dp))
            Text("CENTRO DE ACTIVIDADES", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(12.dp))

            FeatureRow(Icons.Filled.NotificationsActive, "Notificaciones", "Alertas y avisos del sistema", "En desarrollo")
            FeatureRow(Icons.Filled.Timer, "Alarmas y temporizadores", "Actividad y cuenta regresiva", "Planificado")
            FeatureRow(Icons.Filled.BatteryFull, "Batería y dispositivos", "Estado de energía y accesorios", "Planificado")
            FeatureRow(Icons.Filled.FlashOn, "Acciones rápidas", "Accesos configurables", "Planificado")

            Spacer(Modifier.weight(1f))
            Text("Versión 0.1.0 • Interfaz de demostración", color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun FeatureRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    status: String
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Accent, modifier = Modifier.size(23.dp))
            Column(modifier = Modifier.weight(1f).padding(start = 13.dp)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(description, color = Muted, fontSize = 11.sp)
            }
            Text(status, color = Accent, fontSize = 10.sp)
        }
    }
}
