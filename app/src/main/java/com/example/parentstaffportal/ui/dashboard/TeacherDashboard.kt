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
fun TeacherDashboardScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Teacher Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Take Attendance
        DashboardButton(
            label = "Take Attendance",
            onClick = { navController.navigate(NavigationItem.Attendance.route) }
        )

        // Manage Conduct Reports
        DashboardButton(
            label = "Record Conduct / Behaviour",
            onClick = { navController.navigate(NavigationItem.Conduct.route) }
        )

        // Add Grades
        DashboardButton(
            label = "Enter Student Grades",
            onClick = { navController.navigate("add_grade") }
        )

        // View Students (optional later)
        DashboardButton(
            label = "View Student List",
            onClick = { /* TODO: Later */ }
        )
    }
}

@Composable
fun DashboardButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .height(55.dp)
    ) {
        Text(label, style = MaterialTheme.typography.titleMedium)
    }
}
