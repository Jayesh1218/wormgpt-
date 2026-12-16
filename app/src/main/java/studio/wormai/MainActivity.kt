package studio.wormai

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognizerIntent
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

private val Bg = Color(0xFF080B14)
private val Panel = Color(0xFF111827)
private val Muted = Color(0xFF94A3B8)
private val Cyan = Color(0xFF5EEAD4)
private val Violet = Color(0xFF9B8CFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WormTheme { WormApp() } }
    }
}

@Composable
private fun WormTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan, secondary = Violet, background = Bg, surface = Panel,
            onBackground = Color.White, onSurface = Color.White
        ), content = content
    )
}

private data class Module(val name: String, val detail: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)
private val modules = listOf(
    Module("Model Hub", "Connect online providers and local models", Icons.Default.Hub),
    Module("Agent Command", "Coordinate specialist agents and tasks", Icons.Default.Groups),
    Module("Voice Center", "Speech input and spoken interaction", Icons.Default.Mic),
    Module("Multimodal Studio", "Documents, images, audio and video tools", Icons.Default.AutoAwesome),
    Module("Developer Lab", "Code workspace, projects and build pipeline", Icons.Default.Code),
    Module("Automation", "Permission-based workflows and browser tasks", Icons.Default.AccountTree),
    Module("Memory Center", "Manage project context and saved preferences", Icons.Default.Psychology),
    Module("Security Center", "Permissions, privacy and activity audit", Icons.Default.Shield)
)

@Composable
private fun WormApp() {
    var selected by remember { mutableStateOf("Overview") }
    var prompt by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("Local workspace ready · AI providers not connected") }
    val context = LocalContext.current
    val speechLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val spoken = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
        if (!spoken.isNullOrBlank()) prompt = spoken
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "mr-IN")
                putExtra(RecognizerIntent.EXTRA_PROMPT, "WormAI ला तुमची कमांड सांगा")
            }
            runCatching { speechLauncher.launch(intent) }.onFailure { notice = "Speech recognition is unavailable on this device" }
        } else notice = "Microphone permission was not granted"
    }

    Row(Modifier.fillMaxSize().background(Bg)) {
        Column(Modifier.width(76.dp).fillMaxHeight().background(Color(0xFF0D1321)).padding(vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(44.dp).background(Brush.linearGradient(listOf(Cyan, Violet)), RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.AllInclusive, null, tint = Bg, modifier = Modifier.size(29.dp))
            }
            Spacer(Modifier.height(24.dp))
            listOf("Overview", "Agents", "Models", "Studio", "Build", "Security").forEach { item ->
                val icon = when(item) {
                    "Overview" -> Icons.Default.Dashboard
                    "Agents" -> Icons.Default.Groups
                    "Models" -> Icons.Default.Hub
                    "Studio" -> Icons.Default.AutoAwesome
                    "Build" -> Icons.Default.Code
                    else -> Icons.Default.Shield
                }
                NavigationRailItem(selected = selected == item, onClick = { selected = item }, icon = { Icon(icon, null) }, label = null, alwaysShowLabel = false)
            }
            Spacer(Modifier.weight(1f))
            Icon(Icons.Default.Settings, "Settings", tint = Muted, modifier = Modifier.padding(12.dp).clickable { selected = "Settings" })
        }
        Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
            Row(Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("WORMAI STUDIO", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text(selected, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                }
                Surface(color = Color(0xFF18332F), shape = CircleShape) {
                    Text(" LOCAL MODE ", color = Cyan, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 7.dp))
                }
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = PaddingValues(bottom = 28.dp)) {
                item {
                    Box(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF173A48), Color(0xFF30265B), Color(0xFF141B2D))), RoundedCornerShape(24.dp)).padding(20.dp)) {
                        Column {
                            Text("YOUR AI. YOUR WORKSPACE.", color = Cyan, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text("One command. A team of agents.", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            Text("A modular AI workspace built for online and on-device tools.", color = Color(0xFFD0D8E8), fontSize = 13.sp)
                            Spacer(Modifier.height(16.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                StatPill("08", "Modules")
                                StatPill("00", "Providers")
                                StatPill("LOCAL", "Runtime")
                            }
                        }
                    }
                }
                item {
                    Text("COMMAND CENTER", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                    Spacer(Modifier.height(8.dp))
                    Surface(color = Panel, shape = RoundedCornerShape(20.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF26364B))) {
                        Column(Modifier.padding(14.dp)) {
                            OutlinedTextField(value = prompt, onValueChange = { prompt = it }, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Tell WormAI what you want to do…", color = Muted) }, minLines = 2, colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Cyan, unfocusedBorderColor = Color(0xFF334155)))
                            Spacer(Modifier.height(10.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                FilledTonalButton(onClick = {
                                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                                        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                                            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "mr-IN")
                                        }
                                        runCatching { speechLauncher.launch(intent) }.onFailure { notice = "Speech recognition unavailable" }
                                    } else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }) { Icon(Icons.Default.Mic, null); Spacer(Modifier.width(5.dp)); Text("Voice") }
                                Spacer(Modifier.weight(1f))
                                Button(onClick = { notice = if (prompt.isBlank()) "Enter a command first" else "Command saved locally. Connect an AI provider to execute it."; }) {
                                    Text("Run command"); Spacer(Modifier.width(4.dp)); Icon(Icons.Default.ArrowForward, null)
                                }
                            }
                        }
                    }
                }
                item { Text("WORKSPACES", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp) }
                items(modules) { module ->
                    Surface(color = Panel, shape = RoundedCornerShape(17.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF202D40)), modifier = Modifier.fillMaxWidth().clickable { selected = module.name }) {
                        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(42.dp).background(Color(0xFF1C2B40), RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) { Icon(module.icon, null, tint = Cyan) }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(module.name, color = Color.White, fontWeight = FontWeight.SemiBold)
                                Text(module.detail, color = Muted, fontSize = 11.sp)
                            }
                            Icon(Icons.Default.ChevronRight, null, tint = Muted)
                        }
                    }
                }
                item {
                    Surface(color = Color(0xFF2C2417), shape = RoundedCornerShape(14.dp)) {
                        Text(notice, color = Color(0xFFF6D99B), fontSize = 12.sp, modifier = Modifier.padding(13.dp))
                    }
                }
                item {
                    Text("INTEGRATION STATUS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                    Text("No cloud provider is connected yet. No model is represented as connected until credentials and a real health check are configured.", color = Muted, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun StatPill(value: String, label: String) {
    Surface(color = Color(0x443C506A), shape = RoundedCornerShape(12.dp)) {
        Column(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(label, color = Color(0xFFB9C6D8), fontSize = 10.sp)
        }
    }
}
