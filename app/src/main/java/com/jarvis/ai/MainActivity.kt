package com.jarvis.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF07111F)
private val Panel = Color(0xFF101F33)
private val Blue = Color(0xFF238BFF)
private val Orange = Color(0xFFFF8A36)
private val Muted = Color(0xFF91A4BC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { JarvisApp() }
    }
}

private enum class Tab(val label: String) {
    HOME("Home"), AI("AI"), CREATOR("Creator"), TASKS("Tasks"), SETTINGS("Settings")
}

@Composable
private fun JarvisApp() {
    var selected by remember { mutableStateOf(Tab.HOME) }
    var listening by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            secondary = Orange,
            background = Night,
            surface = Panel,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Night,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF0B1727), tonalElevation = 0.dp) {
                    val items = listOf(
                        Tab.HOME to Icons.Default.Home,
                        Tab.AI to Icons.Default.AutoAwesome,
                        Tab.CREATOR to Icons.Default.VideoLibrary,
                        Tab.TASKS to Icons.Default.CalendarMonth,
                        Tab.SETTINGS to Icons.Default.Settings
                    )
                    items.forEach { (tab, icon) ->
                        NavigationBarItem(
                            selected = selected == tab,
                            onClick = { selected = tab },
                            icon = { Icon(icon, contentDescription = tab.label) },
                            label = { Text(tab.label, fontSize = 9.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Blue,
                                selectedTextColor = Color.White,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted,
                                indicatorColor = Color(0xFF172E49)
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selected) {
                Tab.HOME -> HomeScreen(
                    listening = listening,
                    onMicClick = { listening = !listening },
                    modifier = Modifier.padding(padding)
                )
                Tab.AI -> SimpleScreen("INTELLIGENCE", "Your AI brain", "Provider connections and model routing will live here.", Modifier.padding(padding))
                Tab.CREATOR -> SimpleScreen("CREATOR STUDIO", "YouTube intelligence", "Channel analytics, video ideas and competitor insights.", Modifier.padding(padding))
                Tab.TASKS -> SimpleScreen("PRODUCTIVITY", "Your day, organised", "Tasks, reminders, calendar and daily briefings.", Modifier.padding(padding))
                Tab.SETTINGS -> SimpleScreen("SYSTEM", "Jarvis settings", "Voice, API providers, privacy, memory and permissions.", Modifier.padding(padding))
            }
        }
    }
}

@Composable
private fun HomeScreen(listening: Boolean, onMicClick: () -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("J.A.R.V.I.S.", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("PERSONAL INTELLIGENCE SYSTEM", color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp)
                }
                Surface(color = Color(0xFF102B25), shape = CircleShape) {
                    Text("  ONLINE  ", color = Color(0xFF5BE0A0), fontSize = 10.sp, modifier = Modifier.padding(vertical = 7.dp))
                }
            }
        }
        item {
            Box(
                modifier = Modifier.fillMaxWidth().height(285.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier.size(232.dp).background(
                        Brush.radialGradient(listOf(Color(0x44338FFF), Color(0x22238BFF), Color.Transparent)),
                        CircleShape
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    Box(Modifier.size(174.dp).border(1.dp, Color(0x663B9BFF), CircleShape).padding(12.dp).border(1.dp, Color(0x5547B8FF), CircleShape))
                    Box(
                        Modifier.size(112.dp)
                            .shadow(24.dp, CircleShape)
                            .background(Brush.radialGradient(listOf(Color(0xFF8AD8FF), Blue, Color(0xFF103C83))), CircleShape)
                            .border(2.dp, Color(0xFF8CD7FF), CircleShape)
                    )
                }
                Column(Modifier.align(Alignment.BottomCenter), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(if (listening) "LISTENING" else "SYSTEM READY", color = if (listening) Orange else Color(0xFF76BFFF), fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                    Text(if (listening) "Say “Jarvis standby” to pause" else "At your service", color = Muted, fontSize = 12.sp)
                }
            }
        }
        item {
            Button(
                onClick = onMicClick,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (listening) Orange else Blue)
            ) {
                Text(if (listening) "END SESSION" else "ACTIVATE JARVIS", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
        }
        item {
            Text("COMMAND CENTRE", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
        }
        item { FeatureCard("AI CORE", "Groq • Gemini • NVIDIA", "Multi-provider intelligence with automatic fallback", Blue) }
        item { FeatureCard("CREATOR INTELLIGENCE", "YouTube analytics & ideas", "Understand your channel and find your next video", Orange) }
        item { FeatureCard("PERSONAL MEMORY", "Local-first memory", "Projects, preferences, notes and important context", Color(0xFF8B7CFF)) }
        item {
            Text("FOUNDATION BUILD  •  v0.1.0", color = Color(0xFF52677F), fontSize = 9.sp, letterSpacing = 1.3.sp, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, description: String, accent: Color) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(4.dp).height(54.dp).background(accent, RoundedCornerShape(8.dp)))
            Spacer(Modifier.width(14.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, color = accent, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                Text(subtitle, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Text(description, color = Muted, fontSize = 11.sp, lineHeight = 15.sp)
            }
        }
    }
}

@Composable
private fun SimpleScreen(eyebrow: String, title: String, description: String, modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(eyebrow, color = Orange, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Text(title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(description, color = Muted, fontSize = 14.sp, lineHeight = 21.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Text(
                "This department is part of the Jarvis build plan. Its working features will be connected in the next development stages.",
                color = Muted,
                fontSize = 13.sp,
                lineHeight = 20.sp,
                modifier = Modifier.padding(18.dp)
            )
        }
    }
}
