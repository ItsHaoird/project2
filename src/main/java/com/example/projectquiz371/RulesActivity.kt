package com.example.projectquiz371

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class RulesActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val email = intent.getStringExtra("email") ?: ""

        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .widthIn(max = 600.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Quiz Rules", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "• 5 questions\n" +
                                "• Single and multiple-answer questions\n" +
                                "• Confirm answers before submission\n" +
                                "• Timer runs during the quiz"
                    )

                    Spacer(Modifier.height(20.dp))

                    Button(
                        onClick = {
                            startActivity(
                                Intent(this@RulesActivity, QuizActivity::class.java).apply {
                                    putExtra("email", email)
                                }
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start Quiz")
                    }

                    Spacer(Modifier.height(10.dp))

                    TextButton(onClick = { finish() }) {
                        Text("Back")
                    }
                }
            }
        }
    }
}

