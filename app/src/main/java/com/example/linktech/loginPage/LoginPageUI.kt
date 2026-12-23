package com.example.linktech.loginPage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch


@Composable
fun AuthScreen() {

    // Screen selection
    var isLogin by rememberSaveable {
        mutableStateOf(true)
    }

    // Form states
    var name by rememberSaveable {
        mutableStateOf("")
    }

    var email by rememberSaveable {
        mutableStateOf("")
    }

    var password by rememberSaveable {
        mutableStateOf("")
    }

    var confirmPassword by rememberSaveable {
        mutableStateOf("")
    }

    // Checkbox states
    var rememberMe by rememberSaveable {
        mutableStateOf(false)
    }

    var termsAccepted by rememberSaveable {
        mutableStateOf(false)
    }

    // Password visibility
    var passwordVisible by rememberSaveable {
        mutableStateOf(false)
    }

    var confirmPasswordVisible by rememberSaveable {
        mutableStateOf(false)
    }

    // Validation errors
    var nameError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    var emailError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    var passwordError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    var confirmPasswordError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    var termsError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    // Dialog
    var showDialog by rememberSaveable {
        mutableStateOf(false)
    }

    // Snackbar
    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = if (isLogin) "Welcome Back!" else "Create Account",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isLogin) {
                    "Login to continue"
                } else {
                    "Sign up to get started"
                },
                color = MaterialTheme.colorScheme.secondary
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Name field - Sign-up only
            if (!isLogin) {

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        nameError = null
                    },
                    label = {
                        Text("Full Name")
                    },
                    isError = nameError != null,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                if (nameError != null) {
                    Text(
                        text = nameError!!,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            // Email
            EmailField(
                email = email,
                onEmailChange = {
                    email = it
                    emailError = null
                },
                emailError = emailError
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Password
            PasswordField(
                password = password,
                onPasswordChange = {
                    password = it
                    passwordError = null
                },
                passwordVisible = passwordVisible,
                onVisibilityChange = {
                    passwordVisible = !passwordVisible
                },
                passwordError = passwordError
            )

            // Confirm password - Sign-up only
            if (!isLogin) {

                Spacer(modifier = Modifier.height(12.dp))

                PasswordField(
                    password = confirmPassword,
                    onPasswordChange = {
                        confirmPassword = it
                        confirmPasswordError = null
                    },
                    passwordVisible = confirmPasswordVisible,
                    onVisibilityChange = {
                        confirmPasswordVisible = !confirmPasswordVisible
                    },
                    passwordError = confirmPasswordError,
                    label = "Confirm Password"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Remember me - Login only
            if (isLogin) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Checkbox(
                        checked = rememberMe,
                        onCheckedChange = {
                            rememberMe = it
                        }
                    )

                    Text("Remember Me")
                }

            } else {

                // Terms and Conditions - Sign-up only
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Checkbox(
                        checked = termsAccepted,
                        onCheckedChange = {
                            termsAccepted = it
                            termsError = null
                        }
                    )

                    Text("I accept Terms and Conditions")
                }

                if (termsError != null) {
                    Text(
                        text = termsError!!,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Login / Sign-up button
            Button(
                onClick = {

                    // Reset old errors
                    nameError = null
                    emailError = null
                    passwordError = null
                    confirmPasswordError = null
                    termsError = null

                    var isFormValid = true

                    // Name validation
                    if (!isLogin && !isValidName(name)) {
                        nameError = "Name is required"
                        isFormValid = false
                    }

                    // Email validation
                    if (email.isBlank()) {
                        emailError = "Email is required"
                        isFormValid = false

                    } else if (!isValidEmail(email)) {
                        emailError = "Please enter a valid email"
                        isFormValid = false
                    }

                    // Password validation
                    if (password.isBlank()) {
                        passwordError = "Password is required"
                        isFormValid = false

                    } else if (!isValidPassword(password)) {
                        passwordError = "Password must contain at least 8 characters"
                        isFormValid = false
                    }

                    // Confirm password validation
                    if (!isLogin) {

                        if (confirmPassword.isBlank()) {
                            confirmPasswordError =
                                "Confirm password is required"
                            isFormValid = false

                        } else if (password != confirmPassword) {
                            confirmPasswordError =
                                "Passwords do not match"
                            isFormValid = false
                        }

                        if (!termsAccepted) {
                            termsError =
                                "Please accept Terms and Conditions"
                            isFormValid = false
                        }
                    }

                    // Final result
                    if (isFormValid) {

                        if (isLogin) {
                            showDialog = true
                        } else {
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    "Sign-up form validated successfully!"
                                )
                            }
                        }

                    } else {

                        scope.launch {
                            snackbarHostState.showSnackbar(
                                "Please correct the errors"
                            )
                        }
                    }
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = if (isLogin) "Login" else "Sign Up"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Switch between Login and Sign-up
            TextButton(
                onClick = {

                    isLogin = !isLogin

                    nameError = null
                    emailError = null
                    passwordError = null
                    confirmPasswordError = null
                    termsError = null
                }
            ) {

                Text(
                    text = if (isLogin) {
                        "Don't have an account? Sign Up"
                    } else {
                        "Already have an account? Login"
                    }
                )
            }
        }
    }

    // Success Dialog
    if (showDialog) {

        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },

            title = {
                Text("Login Successful")
            },

            text = {
                Text("Your login form has been validated successfully.")
            },

            confirmButton = {

                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun EmailField(
    email: String,
    onEmailChange: (String) -> Unit,
    emailError: String?
) {

    Column {

        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = {
                Text("Email")
            },
            placeholder = {
                Text("Enter your email")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            isError = emailError != null,
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (emailError != null) {
            Text(
                text = emailError,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}


@Composable
fun PasswordField(
    password: String,
    onPasswordChange: (String) -> Unit,
    passwordVisible: Boolean,
    onVisibilityChange: () -> Unit,
    passwordError: String?,
    label: String = "Password"
) {

    Column {

        OutlinedTextField(
            value = password,
            onValueChange = onPasswordChange,
            label = {
                Text(label)
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),

            visualTransformation = if (passwordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),

            trailingIcon = {

                IconButton(
                    onClick = onVisibilityChange
                ) {

                    Icon(
                        imageVector = if (passwordVisible) {
                            Icons.Default.VisibilityOff
                        } else {
                            Icons.Default.Visibility
                        },
                        contentDescription = "Toggle password visibility"
                    )
                }
            },

            isError = passwordError != null
        )

        if (passwordError != null) {
            Text(
                text = passwordError,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}