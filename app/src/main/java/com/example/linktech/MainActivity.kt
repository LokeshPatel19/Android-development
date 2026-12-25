package com.example.linktech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.linktech.contactList.ContactActivity
import com.example.linktech.counterButton.CounterActivity
import com.example.linktech.loginPage.LoginActivity
import com.example.linktech.productNavigation.ProductNavigationActivity
import com.example.linktech.profileCardScreen.ProfileActivity
import com.example.linktech.tipCalculator.TipCalculatorActivity
import com.example.linktech.ui.theme.LinktechTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("lifecycle", "onCreate() is called")
        enableEdgeToEdge()
        setContent {
            LinktechTheme {
                DashboardScreen()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("lifecycle", "onStart() is called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("lifecycle", "onResume() is called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("lifecycle", "onPause() is called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("lifecycle", "onStop() is called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("lifecycle", "onRestart() is called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("lifecycle", "onDestroy() is called")
    }
}

@Composable
fun DashboardScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Mini Projects Hub",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { launchProject(context, ProfileActivity::class.java) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Profile Card")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { launchProject(context, ContactActivity::class.java) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Contact List")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { launchProject(context, CounterActivity::class.java) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Count Button")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { launchProject(context, LoginActivity::class.java) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login Screen")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { launchProject(context, TipCalculatorActivity::class.java) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tip Calculator Screen")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { launchProject(context, ProductNavigationActivity::class.java) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Products Screen")
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

private fun launchProject(context: Context, destination: Class<*>) {
    val intent = Intent(context, destination)
    context.startActivity(intent)
}