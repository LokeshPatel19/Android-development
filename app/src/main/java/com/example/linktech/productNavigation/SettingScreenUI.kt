package com.example.linktech.productNavigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun SettingsScreen(
    onBackClick: () -> Unit
) {

    var darkMode by rememberSaveable {
        mutableStateOf(false)
    }

    var notifications by rememberSaveable {
        mutableStateOf(true)
    }

    Scaffold(

        topBar = {
            TopAppBar(

                title = {
                    Text("Settings")
                },

                navigationIcon = {
                    TextButton(
                        onClick = onBackClick
                    ) {
                        Text("Back")
                    }
                }
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // Dark Mode
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "Dark Mode",
                    style = MaterialTheme.typography.titleMedium
                )

                Switch(
                    checked = darkMode,
                    onCheckedChange = {
                        darkMode = it
                    }
                )
            }

            HorizontalDivider()

            // Notifications
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "Notifications",
                    style = MaterialTheme.typography.titleMedium
                )

                Switch(
                    checked = notifications,
                    onCheckedChange = {
                        notifications = it
                    }
                )
            }

            HorizontalDivider()

            // About
            Column {

                Text(
                    text = "About Application",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Day 08 Navigation Compose Demo",
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    text = "Version 1.0",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}