package com.example.linktech.productNavigation

object Routes {

    const val HOME = "home"

    const val DETAIL = "detail/{productId}"

    const val SETTINGS = "settings"

    fun detailRoute(productId: Int): String {
        return "detail/$productId"
    }
}