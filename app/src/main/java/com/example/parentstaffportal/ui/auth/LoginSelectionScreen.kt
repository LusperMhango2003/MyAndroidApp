package com.example.parentstaffportal.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LoginSelectionScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("School Portal", style = MaterialTheme.typography.headlineLarge)

        Spacer(Modifier.height(40.dp))

        Button(
            onClick = { navController.navigate("parent_login") },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Parent Login") }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("teacher_login") },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Teacher / Staff Login") }
    }
}
