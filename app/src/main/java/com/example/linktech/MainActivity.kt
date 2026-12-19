package com.example.linktech

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.linktech.ui.theme.LinktechTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("lifecycle", "onCreate() is called")
        enableEdgeToEdge()
        setContent {
            LinktechTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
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
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LinktechTheme {
        Greeting("Android")
    }
}