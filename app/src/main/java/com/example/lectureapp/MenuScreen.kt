package com.example.lectureapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MenuScreen(
    onCalculatorClick: () -> Unit,
    onNotepadClick: () -> Unit
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Menu Utama", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(32.dp))

            Button(onClick = onCalculatorClick, modifier = Modifier.width(200.dp)) {
                Text(text = "Kalkulator")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onNotepadClick, modifier = Modifier.width(200.dp)) {
                Text(text = "Notepad")
            }
        }
    }
}