package com.example.linktech.productNavigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {

    // Create NavController
    val navController = rememberNavController()

    // Sample product data
    val products = listOf(

        Product(
            id = 101,
            name = "Headphones",
            price = 1999.0,
            description = "Wireless headphones with clear sound."
        ),

        Product(
            id = 102,
            name = "Smart Watch",
            price = 2999.0,
            description = "Smart watch with fitness tracking."
        ),

        Product(
            id = 103,
            name = "Keyboard",
            price = 1499.0,
            description = "Mechanical keyboard for productivity."
        ),

        Product(
            id = 104,
            name = "Mouse",
            price = 799.0,
            description = "Wireless mouse with ergonomic design."
        ),

        Product(
            id = 105,
            name = "Monitor",
            price = 8999.0,
            description = "Full HD monitor for work and entertainment."
        ),

        Product(
            id = 106,
            name = "Laptop Stand",
            price = 1199.0,
            description = "Adjustable stand for your laptop."
        ),

        Product(
            id = 107,
            name = "USB Hub",
            price = 599.0,
            description = "Multi-port USB hub."
        ),

        Product(
            id = 108,
            name = "Webcam",
            price = 2499.0,
            description = "HD webcam for video meetings."
        ),

        Product(
            id = 109,
            name = "Speaker",
            price = 1799.0,
            description = "Portable Bluetooth speaker."
        ),

        Product(
            id = 110,
            name = "Power Bank",
            price = 1299.0,
            description = "Portable charging power bank."
        )
    )

    // Navigation graph
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        // HOME SCREEN
        composable(
            route = Routes.HOME
        ) {

            HomeScreen(

                products = products,

                onProductClick = { productId ->

                    navController.navigate(
                        Routes.detailRoute(productId)
                    )
                },

                onSettingsClick = {

                    navController.navigate(
                        Routes.SETTINGS
                    )
                }
            )
        }

        // DETAIL SCREEN
        composable(

            route = Routes.DETAIL,

            arguments = listOf(

                navArgument("productId") {
                    type = NavType.IntType
                }
            )

        ) { backStackEntry ->

            // Receive product ID
            val productId = backStackEntry.arguments
                ?.getInt("productId")

            // Find selected product
            val selectedProduct = products.find {
                it.id == productId
            }

            DetailScreen(

                product = selectedProduct,

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // SETTINGS SCREEN
        composable(
            route = Routes.SETTINGS
        ) {

            SettingsScreen(

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}