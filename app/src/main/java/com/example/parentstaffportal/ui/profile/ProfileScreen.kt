package com.example.parentstaffportal.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen() {

    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scroll),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Profile Icon
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )

        Text(
            text = "My Profile",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        // Profile Info List Section
        ProfileField(title = "First Name", value = "James")
        ProfileField(title = "Surname", value = "Chirwa")
        ProfileField(title = "Reg Number", value = "SC/2023/048")
        ProfileField(title = "Class", value = "Form 3B")
        ProfileField(title = "Guardian Contact", value = "0991 234 567")
        ProfileField(title = "Academic Performance", value = "Good")
        ProfileField(title = "Financial Balance", value = "MK 25,000")
        ProfileField(title = "Status", value = "Active")
    }
}

@Composable
fun ProfileField(title: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Text(text = title, fontWeight = FontWeight.SemiBold)
        Text(text = value, fontSize = 14.sp)
        Divider(modifier = Modifier.padding(top = 6.dp))
    }
}
