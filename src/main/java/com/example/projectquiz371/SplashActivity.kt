package com.example.projectquiz371

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                LaunchedEffect(Unit) {
                    delay(1200)
                    startActivity(Intent(this@SplashActivity, AuthChoiceActivity::class.java))
                    finish()
                }
                Surface { Text("Project Quiz 371", style = MaterialTheme.typography.headlineMedium) }
            }
        }
    }
}
