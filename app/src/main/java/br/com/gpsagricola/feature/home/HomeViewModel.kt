package br.com.gpsagricola.feature.home
import android.Manifest
import android.app.Application
import android.content.pm.PackageManager
import android.location.LocationManager
import androidx.activity.result.ActivityResultLauncher
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.runtime.*
class HomeViewModel(private val app: Application, private val request: ActivityResultLauncher<Array<String>>) : AndroidViewModel(app) {
    var gpsAvailable by mutableStateOf(false); private set
    fun refreshGps() { val lm = app.getSystemService(LocationManager::class.java); gpsAvailable = (ContextCompatCheck(app, Manifest.permission.ACCESS_FINE_LOCATION) && (lm.isProviderEnabled(LocationManager.GPS_PROVIDER) || lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER))) }
    fun requestPermission() = request.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    companion object { fun factory(app: Application, request: ActivityResultLauncher<Array<String>>) = object : ViewModelProvider.Factory { override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>) = HomeViewModel(app, request) as T } }
}
private fun ContextCompatCheck(app: Application, permission: String) = androidx.core.content.ContextCompat.checkSelfPermission(app, permission) == PackageManager.PERMISSION_GRANTED
