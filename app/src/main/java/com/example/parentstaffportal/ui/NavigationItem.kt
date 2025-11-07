package com.example.parentstaffportal.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationItem(
    val route: String,
    val icon: ImageVector,
    val title: String
) {

    object Profile : NavigationItem("profile", Icons.Default.Home, "Profile")
    object Attendance : NavigationItem("attendance", Icons.Default.Check, "Attendance")
    object Conduct : NavigationItem("conduct", Icons.Default.Report, "Conduct")
    object AddConduct : NavigationItem("add_conduct", Icons.Default.Add, "Add Report")

    companion object {
        // Bottom navigation items only:
        val items = listOf(Profile, Attendance, Conduct)
    }
}
