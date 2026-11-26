package com.example.parcial2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.parcial2.ui.navigations.AppNavigation
import com.example.parcial2.ui.theme.Parcial2Theme
import com.example.parcial2.viewmodel.TripViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Parcial2Theme {
                val vm: TripViewModel = viewModel()
                AppNavigation(vm)
            }
        }
    }
}