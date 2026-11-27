package com.example.helbideformateatzailea

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.helbideformateatzailea.ui.theme.HelbideFormateatzaileaTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.helbideformateatzailea.ui.screens.HelbideFormateatzaileaScreen
import com.example.helbideformateatzailea.viewmodel.HelbideFormateatzaileViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelbideFormateatzaileaTheme {
                val vm : HelbideFormateatzaileViewModel = viewModel()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HelbideFormateatzaileaScreen(vm, modifier = Modifier.padding(innerPadding))
                }

            }
        }
    }
}

