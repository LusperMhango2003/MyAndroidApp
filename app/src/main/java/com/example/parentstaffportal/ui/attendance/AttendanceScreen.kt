package com.example.parentstaffportal.ui.attendance

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Student(
    val name: String,
    var status: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceScreen() {

    var selectedClass by remember { mutableStateOf("Form 1A") }
    val classList = listOf("Form 1A", "Form 2B", "Form 3C", "Form 4D")

    var searchQuery by remember { mutableStateOf("") }

    var expanded by remember { mutableStateOf(false) }

    // Sample student list (later replaced with backend data)
    var students by remember {
        mutableStateOf(
            listOf(
                Student("James Banda", "Present"),
                Student("Lusungu Mhango", "Absent"),
                Student("Mary Chimwemwe", "Present"),
                Student("Chikondi Phiri", "Present")
            )
        )
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(text = "Class:", style = MaterialTheme.typography.titleMedium)

        // Dropdown for Class
        Box {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(selectedClass)
                Icon(
                    if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                    contentDescription = null
                )
            }

            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                classList.forEach { className ->
                    DropdownMenuItem(
                        text = { Text(className) },
                        onClick = {
                            selectedClass = className
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search Student") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Attendance List
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(students) { student ->
                AttendanceRow(student) { newStatus ->
                    students = students.map {
                        if (it.name == student.name) it.copy(status = newStatus) else it
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Save Button
        Button(
            onClick = { /* Save action to backend later */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Attendance")
        }
    }
}

@Composable
fun AttendanceRow(student: Student, onStatusChange: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(student.name, style = MaterialTheme.typography.bodyLarge)

        Row {
            FilterChip(
                selected = student.status == "Present",
                onClick = { onStatusChange("Present") },
                label = { Text("Present") }
            )
            Spacer(modifier = Modifier.width(8.dp))
            FilterChip(
                selected = student.status == "Absent",
                onClick = { onStatusChange("Absent") },
                label = { Text("Absent") }
            )
        }
    }
}
