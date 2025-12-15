package com.example.projectquiz371

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

class AuthChoiceActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Column {
                    Button(onClick = {
                        startActivity(
                            Intent(
                                this@AuthChoiceActivity,
                                LoginActivity::class.java
                            )
                        )
                    }) {
                        Text("Login")
                    }

                    Button(onClick = {
                        startActivity(
                            Intent(
                                this@AuthChoiceActivity,
                                RegisterActivity::class.java
                            )
                        )
                    }) {
                        Text("Register")
                    }
                }
            }
        }
    }
}

