package br.com.gpsagricola.feature.home
import android.location.Location
import androidx.compose.runtime.DisposableEffect
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.layout.*; import androidx.compose.material.icons.Icons; import androidx.compose.material.icons.filled.*; import androidx.compose.material3.*; import androidx.compose.material3.ExperimentalMaterial3Api; import androidx.compose.runtime.*; import androidx.compose.ui.Alignment; import androidx.compose.ui.Modifier; import androidx.compose.ui.unit.dp
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun HomeScreen(vm: HomeViewModel, go: (String)->Unit) { LaunchedEffect(Unit) { vm.refreshGps() }; Scaffold(topBar={TopAppBar(title={Text("GPS AGRÍCOLA")})}) { p -> Column(Modifier.padding(p).padding(24.dp).fillMaxSize(), verticalArrangement=Arrangement.spacedBy(14.dp), horizontalAlignment=Alignment.CenterHorizontally) { StatusCard("GPS", if(vm.gpsAvailable) "Disponível" else "Indisponível", vm.gpsAvailable); StatusCard("Modo", "Funcionamento offline", true); Spacer(Modifier.height(10.dp)); listOf("Mapear lavoura" to "field", "Planejar pulverização" to "planning", "Iniciar pulverização" to "navigation", "Histórico" to "coverage").forEach { (label, route) -> Button({ go(route) }, Modifier.fillMaxWidth()) { Text(label) } }; if(!vm.gpsAvailable) TextButton({ vm.requestPermission() }) { Text("Conceder acesso ao GPS") } } } }
@Composable private fun StatusCard(label:String, value:String, ok:Boolean) { Card(Modifier.fillMaxWidth()) { Row(Modifier.padding(16.dp), horizontalArrangement=Arrangement.SpaceBetween) { Text(label); Text(value, color=if(ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error) } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun MappingScreen(vm: HomeViewModel, back: () -> Unit) {
    DisposableEffect(Unit) { vm.startLocationUpdates(); onDispose { vm.stopLocationUpdates() } }
    Scaffold(topBar={TopAppBar(title={Text("Mapear lavoura")}, navigationIcon={IconButton(back){Icon(Icons.Default.ArrowBack,"Voltar")}})}) { p ->
        Column(Modifier.padding(p).padding(24.dp).fillMaxSize(), verticalArrangement=Arrangement.spacedBy(12.dp)) {
            Text("Localização GPS", style=MaterialTheme.typography.headlineSmall)
            StatusCard("Estado do GPS", vm.locationState.label(), vm.locationState == LocationState.ACTIVE)
            if (vm.locationState == LocationState.NO_PERMISSION) {
                Text("Permissão de localização necessária para receber a posição do dispositivo.")
                Button(onClick = vm::requestPermission) { Text("Conceder acesso ao GPS") }
            } else {
                LocationValue("Latitude", vm.lastLocation?.latitude?.toString() ?: "Aguardando posição")
                LocationValue("Longitude", vm.lastLocation?.longitude?.toString() ?: "Aguardando posição")
                LocationValue("Precisão", vm.lastLocation?.let { "%.1f m".format(Locale.US, it.accuracy) } ?: "Aguardando posição")
                LocationValue("Última atualização", vm.lastUpdateTime?.let { SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date(it)) } ?: "Aguardando posição")
            }
        }
    }
}
@Composable private fun LocationValue(label: String, value: String) { Row(Modifier.fillMaxWidth(), horizontalArrangement=Arrangement.SpaceBetween) { Text(label); Text(value) } }
private fun LocationState.label() = when (this) { LocationState.AWAITING -> "Aguardando sinal"; LocationState.ACTIVE -> "Ativo"; LocationState.DISABLED -> "GPS desativado"; LocationState.NO_PERMISSION -> "Sem permissão" }
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun PlaceholderScreen(title:String, back:()->Unit) { Scaffold(topBar={TopAppBar(title={Text(title)}, navigationIcon={IconButton(back){Icon(Icons.Default.ArrowBack,"Voltar")}})}) { p -> Column(Modifier.padding(p).padding(24.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) { Text(title, style=MaterialTheme.typography.headlineSmall); Text("Esta área está preparada para a próxima fase e ainda não implementa medições ou navegação real.") } } }
