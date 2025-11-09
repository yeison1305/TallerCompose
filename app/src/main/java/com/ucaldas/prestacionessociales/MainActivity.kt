package com.ucaldas.prestacionessociales

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.ucaldas.prestacionessociales.ui.theme.PrestacionesDuqueYeisonTheme
import com.ucaldas.prestacionessociales.uim.PrestacionesScreen
import com.ucaldas.prestacionessociales.viewmodel.PrestacionesViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: PrestacionesViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrestacionesDuqueYeisonTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PrestacionesScreen(viewModel = viewModel)
                }
            }
        }
    }
}