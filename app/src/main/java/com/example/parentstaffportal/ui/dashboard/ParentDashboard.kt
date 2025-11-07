package com.example.parentstaffportal.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.parentstaffportal.navigation.NavigationItem

@Composable
fun ParentDashboardScreen(
    navController: NavController,
    studentName: String = "Lusungu Mhango",
    className: String = "Form 3A",
    attendancePercentage: Int = 87,
    conductReports: Int = 3
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {

        // Greeting
        Text(
            text = "Welcome, $studentName",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Class: $className",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(Modifier.height(24.dp))

        // Attendance Summary Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            onClick = { navController.navigate(NavigationItem.Attendance.route) }
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text("Attendance Summary", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text("$attendancePercentage% Present", style = MaterialTheme.typography.bodyLarge)
                Text("Tap to view details →", style = MaterialTheme.typography.bodySmall)
            }
        }

        // Conduct Report Summary Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            onClick = { navController.navigate(NavigationItem.Conduct.route) }
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text("Conduct Reports", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text("$conductReports Reports", style = MaterialTheme.typography.bodyLarge)
                Text("Tap to view details →", style = MaterialTheme.typography.bodySmall)
            }
        }

        // Grades Summary Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            onClick = { navController.navigate("grades_screen") }
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text("Grades & Performance", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text("View full academic report →", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
