package com.example.parentstaffportal.ui.grades

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class GradeRecord(
    val subject: String,
    val grade: String
)

@Composable
fun GradesScreen(navController: NavController) {

    // Dummy data — will be replaced with Room DB later
    val grades = listOf(
        GradeRecord("Mathematics", "A"),
        GradeRecord("English", "B+"),
        GradeRecord("Biology", "C"),
        GradeRecord("Chemistry", "A-"),
        GradeRecord("Geography", "B"),
        GradeRecord("Chichewa", "A")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Academic Performance",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(grades) { gradeItem ->
                GradeCard(gradeItem)
            }
        }
    }
}

@Composable
fun GradeCard(item: GradeRecord) {

    val gradeColor = when(item.grade) {
        "A", "A+", "A-" -> MaterialTheme.colorScheme.primary
        "B", "B+" -> MaterialTheme.colorScheme.tertiary
        "C", "D", "E" -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.outline
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(item.subject, style = MaterialTheme.typography.titleMedium)

            Text(
                item.grade,
                style = MaterialTheme.typography.titleMedium.copy(color = gradeColor)
            )
        }
    }
}
