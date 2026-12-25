package com.example.linktech.productNavigation


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun DetailScreen(
    product: Product?,
    onBackClick: () -> Unit
) {

    Scaffold(

        topBar = {
            TopAppBar(

                title = {
                    Text("Product Details")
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

            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            if (product != null) {

                Text(
                    text = product.name,
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    text = "Product ID: ${product.id}",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Price: ₹${product.price}",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodyLarge
                )

            } else {

                Text(
                    text = "Product not found",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}