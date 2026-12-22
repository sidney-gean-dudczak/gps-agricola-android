package br.com.gpsagricola.core.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import br.com.gpsagricola.feature.home.*
@Composable fun AppNavHost(vm: HomeViewModel) { val nav = rememberNavController(); NavHost(nav, "home") {
    composable("home") { HomeScreen(vm) { nav.navigate(it) } }
    composable("field") { MappingScreen(vm) { nav.popBackStack() } }
    listOf("planning" to "Planejar pulverização", "navigation" to "Iniciar pulverização", "coverage" to "Histórico").forEach { (route, title) -> composable(route) { PlaceholderScreen(title) { nav.popBackStack() } } }
} }
