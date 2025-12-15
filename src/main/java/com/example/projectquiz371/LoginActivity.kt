package com.example.projectquiz371

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.projectquiz371.data.UserStore

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = UserStore(this)

        setContent {
            MaterialTheme {
                var email by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }
                var msg by remember { mutableStateOf<String?>(null) }

                msg?.let {
                    AlertDialog(
                        onDismissRequest = { msg = null },
                        confirmButton = { TextButton(onClick = { msg = null }) { Text("OK") } },
                        title = { Text("Login") },
                        text = { Text(it) }
                    )
                }

                Column(Modifier.fillMaxSize().padding(24.dp)) {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation()
                    )

                    Spacer(Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val e = email.trim()
                            val p = password

                            if (e.isBlank() || p.isBlank()) {
                                msg = "Please enter email and password."
                                return@Button
                            }

                            if (store.login(e, p)) {
                                startActivity(
                                    Intent(this@LoginActivity, RulesActivity::class.java).apply {
                                        putExtra("email", e)
                                    }
                                )
                                finish()
                            } else {
                                msg = "Invalid login (or not registered)."
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Login")
                    }
                }
            }
        }

    }
}
