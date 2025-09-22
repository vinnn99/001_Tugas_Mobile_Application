package com.example.tugasmobileapps

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Page1(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Ini Halaman 1", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { navController.navigate(NavRoutes.Page2.route) }) {
            Text("Ke Halaman 2")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { navController.navigate(NavRoutes.Page3.route) }) {
            Text("Ke Halaman 3")
        }
    }
}
