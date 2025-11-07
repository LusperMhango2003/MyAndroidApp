package com.example.parentstaffportal.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.parentstaffportal.ui.auth.LoginSelectionScreen
import com.example.parentstaffportal.ui.auth.ParentLoginScreen
import com.example.parentstaffportal.ui.auth.TeacherLoginScreen
import com.example.parentstaffportal.ui.dashboard.ParentDashboardScreen
import com.example.parentstaffportal.ui.dashboard.TeacherDashboardScreen
import com.example.parentstaffportal.ui.attendance.AttendanceScreen
import com.example.parentstaffportal.ui.conduct.AddConductScreen
import com.example.parentstaffportal.ui.conduct.ConductScreen
import com.example.parentstaffportal.ui.profile.ProfileScreen
import com.example.parentstaffportal.ui.grades.GradesScreen
import com.example.parentstaffportal.ui.grades.AddGradeScreen


@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "login_selection",
        modifier = modifier
    ) {

        composable("login_selection") { LoginSelectionScreen(navController) }
        composable("parent_login") { ParentLoginScreen(navController) }
        composable("teacher_login") { TeacherLoginScreen(navController) }

        composable("parent_dashboard") { ParentDashboardScreen(navController) }
        composable("teacher_dashboard") { TeacherDashboardScreen(navController) }

        composable(NavigationItem.Profile.route) { ProfileScreen() }
        composable(NavigationItem.Attendance.route) { AttendanceScreen() }
        composable(NavigationItem.Conduct.route) { ConductScreen(navController) }
        composable("grades_screen") { GradesScreen(navController) }


        composable(NavigationItem.AddConduct.route) {
            AddConductScreen(
                onSave = { _, _ -> navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
        composable("add_grade") {
            AddGradeScreen(navController)
        }


    }
}
