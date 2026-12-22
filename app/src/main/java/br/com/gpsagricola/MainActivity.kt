package br.com.gpsagricola

import android.Manifest
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.gpsagricola.core.navigation.AppNavHost
import br.com.gpsagricola.core.ui.theme.GpsAgricolaTheme
import br.com.gpsagricola.feature.home.HomeViewModel

class MainActivity : ComponentActivity() {
    private val locationPermission = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { }
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent {
        val vm: HomeViewModel = viewModel(factory = HomeViewModel.factory(application, locationPermission))
        GpsAgricolaTheme { AppNavHost(vm) }
    } }
}
