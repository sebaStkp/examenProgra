package com.example.seba.features.dollar.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.koin.androidx.compose.koinViewModel

import java.text.SimpleDateFormat
import java.util.*

fun Long.toDateTimeString(): String {
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    return sdf.format(Date(this))
}

@Composable
fun DollarScreen(viewModelDollar: DollarViewModel = koinViewModel()) {
    val state = viewModelDollar.state.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        when (val stateValue = state.value) {
            is DollarViewModel.DollarStateUI.Error -> {
                Text(stateValue.message)
            }
            DollarViewModel.DollarStateUI.Loading -> {}
            is DollarViewModel.DollarStateUI.Success -> {
//                stateValue.data.dollarOfficial?.let { Text(it) }
//                stateValue.data.dollarParelelo?.let { Text(it) }
                // Formatear y mostrar el timestamp
                Text("Actualizado: ${stateValue.data.timestamp.toDateTimeString()}")
            }
        }
    }
}
