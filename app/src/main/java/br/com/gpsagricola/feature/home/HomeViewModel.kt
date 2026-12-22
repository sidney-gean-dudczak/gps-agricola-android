package br.com.gpsagricola.feature.home
import android.Manifest
import android.app.Application
import android.content.pm.PackageManager
import android.location.LocationManager
import android.location.LocationListener
import android.location.Location
import android.os.Looper
import androidx.activity.result.ActivityResultLauncher
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.runtime.*
class HomeViewModel(private val app: Application, private val request: ActivityResultLauncher<Array<String>>) : AndroidViewModel(app) {
    var gpsAvailable by mutableStateOf(false); private set
    var locationState by mutableStateOf(LocationState.AWAITING); private set
    var lastLocation by mutableStateOf<Location?>(null); private set
    var lastUpdateTime by mutableStateOf<Long?>(null); private set
    private val locationManager = app.getSystemService(LocationManager::class.java)
    private val locationListener = object : LocationListener {
        override fun onLocationChanged(location: Location) {
            lastLocation = location
            lastUpdateTime = System.currentTimeMillis()
            locationState = LocationState.ACTIVE
        }
        override fun onProviderDisabled(provider: String) { refreshLocationState() }
        override fun onProviderEnabled(provider: String) { refreshLocationState() }
    }
    fun refreshGps() { val lm = app.getSystemService(LocationManager::class.java); gpsAvailable = (ContextCompatCheck(app, Manifest.permission.ACCESS_FINE_LOCATION) && (lm.isProviderEnabled(LocationManager.GPS_PROVIDER) || lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER))) }
    fun requestPermission() = request.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    fun startLocationUpdates() {
        refreshLocationState()
        if (locationState == LocationState.NO_PERMISSION || locationState == LocationState.DISABLED) return
        try {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000L, 1f, locationListener, Looper.getMainLooper())
        } catch (_: SecurityException) {
            locationState = LocationState.NO_PERMISSION
        } catch (_: IllegalArgumentException) {
            locationState = LocationState.DISABLED
        }
    }
    fun stopLocationUpdates() = locationManager.removeUpdates(locationListener)
    fun refreshLocationState() {
        val hasPermission = hasLocationPermission(app)
        locationState = when {
            !hasPermission -> LocationState.NO_PERMISSION
            !locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationState.DISABLED
            lastLocation == null -> LocationState.AWAITING
            else -> LocationState.ACTIVE
        }
        refreshGps()
    }
    companion object { fun factory(app: Application, request: ActivityResultLauncher<Array<String>>) = object : ViewModelProvider.Factory { override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>) = HomeViewModel(app, request) as T } }
}
private fun ContextCompatCheck(app: Application, permission: String) = androidx.core.content.ContextCompat.checkSelfPermission(app, permission) == PackageManager.PERMISSION_GRANTED
private fun hasLocationPermission(app: Application) = ContextCompatCheck(app, Manifest.permission.ACCESS_FINE_LOCATION) || ContextCompatCheck(app, Manifest.permission.ACCESS_COARSE_LOCATION)
enum class LocationState { AWAITING, ACTIVE, DISABLED, NO_PERMISSION }
