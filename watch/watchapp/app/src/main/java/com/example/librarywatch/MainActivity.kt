package com.example.librarywatch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.wear.compose.material.ExperimentalWearMaterialApi
import com.example.librarywatch.ui.screens.AppNavHost
import com.example.librarywatch.ui.theme.LibraryWatchTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalWearMaterialApi::class, ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LibraryWatchTheme {
                AppNavHost()
            }
        }
    }
}
