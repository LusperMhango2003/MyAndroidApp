package com.example.parentstaffportal.ui.conduct

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.parentstaffportal.navigation.NavigationItem

data class ConductRecord(
    val date: String,
    val issue: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConductScreen(navController: NavController) {

    var records by remember {
        mutableStateOf(
            listOf(
                ConductRecord("10/10/2023", "Late to class"),
                ConductRecord("12/10/2023", "Unfinished homework"),
                ConductRecord("15/10/2023", "Talking during lessons"),
                ConductRecord("02/11/2023", "Disrespect to prefect")
            )
        )
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navController.navigate(NavigationItem.AddConduct.route)
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add Conduct Report")
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "Behavior & Conduct Reports",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(records) { record ->
                    ConductItem(record)
                }
            }
        }
    }
}

@Composable
fun ConductItem(record: ConductRecord) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(text = "Date: ${record.date}", fontWeight = FontWeight.SemiBold)
        Text(text = "Issue: ${record.issue}")
        Divider(modifier = Modifier.padding(top = 8.dp))
    }
}
