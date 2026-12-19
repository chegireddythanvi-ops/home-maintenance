package com.example.homemaintenance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.homemaintenance.ui.AppRoot
import com.example.homemaintenance.ui.theme.HomeMaintenanceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as HomeMaintenanceApp).container
        setContent {
            HomeMaintenanceTheme {
                AppRoot(container)
            }
        }
    }
}
