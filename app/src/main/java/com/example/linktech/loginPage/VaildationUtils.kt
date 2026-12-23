package com.example.linktech.loginPage

import android.util.Patterns

fun isValidEmail(email: String): Boolean {
    return Patterns.EMAIL_ADDRESS
        .matcher(email.trim())
        .matches()
}

fun isValidPassword(password: String): Boolean {
    return password.length >= 8
}

fun isValidName(name: String): Boolean {
    return name.isNotBlank()
}