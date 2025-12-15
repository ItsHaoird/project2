package com.example.projectquiz371

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import com.example.projectquiz371.data.StatsStore

class HistoryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val email = intent.getStringExtra("email") ?: ""
        val stats = StatsStore(this)

        setContent {
            MaterialTheme { Text(stats.getHistory(email)) }
        }
    }
}
