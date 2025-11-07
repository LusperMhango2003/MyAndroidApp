package com.example.parentstaffportal.ui.grades

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AddGradeScreen(
    navController: NavController,
    onSave: (String, String, String) -> Unit = { _, _, _ -> }
) {

    var regNo by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text("Enter Student Grade", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = regNo, onValueChange = { regNo = it },
            label = { Text("Student Reg Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = subject, onValueChange = { subject = it },
            label = { Text("Subject (e.g. Mathematics)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = grade, onValueChange = { grade = it },
            label = { Text("Grade (A, B+, C, D...)") },
            modifier = Modifier.fillMaxWidth()
        )

        if (error.isNotEmpty()) Text(error, color = MaterialTheme.colorScheme.error)

        Spacer(Modifier.height(24.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                if (regNo.isBlank() || subject.isBlank() || grade.isBlank()) {
                    error = "All fields are required"
                } else {
                    onSave(regNo, subject, grade)
                    navController.popBackStack()
                }
            }
        ) { Text("Save Grade") }
    }
}
