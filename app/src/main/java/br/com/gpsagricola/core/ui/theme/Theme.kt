package br.com.gpsagricola.core.ui.theme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
private val Colors = lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF3F6B3F), secondary = androidx.compose.ui.graphics.Color(0xFF6B5E2E), surface = androidx.compose.ui.graphics.Color(0xFFF8F9F4))
@Composable fun GpsAgricolaTheme(content: @Composable () -> Unit) { MaterialTheme(colorScheme = Colors, content = content) }
