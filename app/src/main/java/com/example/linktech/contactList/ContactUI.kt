package com.example.linktech.contactList

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showSystemUi = true)
@Composable
fun ContactScreenUI() {

    Column {
        CenterAlignedTopAppBar(
            title = {
                Text("Contacts")
            },
            navigationIcon = {
                Text("Back")
            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search"
                    )
                }
            },
            colors = TopAppBarColors(
                containerColor = Color.Blue,
                scrolledContainerColor = Color.Cyan,
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White,
                subtitleContentColor = Color.Gray
            )
        )

        ContactListUI()
    }
}


@Composable
fun ContactListUI() {

    val contacts = listOf(
        Contact(id = 1, name = "Lokesh", number = 9123456789),
        Contact(id = 2, name = "Rahul", number = 9987654321),
        Contact(id = 3, name = "Amit", number = 9123456789),
        Contact(id = 4, name = "Vipin", number = 9123456789),
        Contact(id = 5, name = "Sumit", number = 9123456789),
        Contact(id = 6, name = "Atharva", number = 9123456789),
        Contact(id = 7, name = "Mahesh", number = 9123456789),
        Contact(id = 8, name = "Arsh", number = 9123456789),
        Contact(id = 9, name = "Swapnil", number = 9123456789),
        Contact(id = 10, name = "Swaraj", number = 9123456789),
        Contact(id = 11, name = "Renuka", number = 9123456789),
        Contact(id = 12, name = "Vaisnavi", number = 9123456789),
        Contact(id = 13, name = "Rohan", number = 9123456789),
        Contact(id = 14, name = "Varun", number = 9123456789),
        Contact(id = 15, name = "Rakesh", number = 9123456789),
        Contact(id = 16, name = "Sonu", number = 9123456789),
        Contact(id = 17, name = "Rohit", number = 9123456789),
        Contact(id = 18, name = "Tommy", number = 9123456789),
        Contact(id = 19, name = "Loki", number = 9123456789),
        Contact(id = 20, name = "Thor", number = 9123456789),
    )

    LazyColumn (modifier = Modifier.padding(16.dp)){
        item {
            Text("All Contacts")
            Spacer(modifier = Modifier.height(20.dp))
        }

        items(contacts) { contact ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            ) {
                Row (modifier = Modifier.padding(10.dp)){
                    Box(
                        modifier = Modifier

                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4B0082))
                            .border(2.dp, Color.Black, shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = contact.name.firstOrNull()?.uppercase() ?: "",
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column (modifier = Modifier
                        .weight(1f)
                        .align(alignment = Alignment.CenterVertically)){
                        Text(contact.name)
                        Text("${contact.number}")
                    }

                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = "Call",
                        )
                    }
                }
            }
        }
    }
}

