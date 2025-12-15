package com.example.projectquiz371

import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.projectquiz371.data.UserStore

class RegisterActivity : ComponentActivity() {

    private fun nameValid(s: String) = s.trim().length in 3..30
    private fun emailValid(s: String) = Patterns.EMAIL_ADDRESS.matcher(s.trim()).matches()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = UserStore(this)

        setContent {
            MaterialTheme {
                var firstName by remember { mutableStateOf("") }
                var familyName by remember { mutableStateOf("") }
                var dob by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }

                var dialogMsg by remember { mutableStateOf<String?>(null) }

                dialogMsg?.let { msg ->
                    AlertDialog(
                        onDismissRequest = { dialogMsg = null },
                        confirmButton = { TextButton(onClick = { dialogMsg = null }) { Text("OK") } },
                        title = { Text("Registration") },
                        text = { Text(msg) }
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .widthIn(max = 600.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Register", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        value = firstName,
                        onValueChange = { firstName = it },
                        label = { Text("First name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = familyName,
                        onValueChange = { familyName = it },
                        label = { Text("Family name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = dob,
                        onValueChange = { dob = it },
                        label = { Text("Date of birth (MM/DD/YYYY)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation()
                    )

                    Spacer(Modifier.height(18.dp))

                    Button(
                        onClick = {
                            val e = email.trim()
                            val fn = firstName.trim()
                            val ln = familyName.trim()
                            val d = dob.trim()
                            val pw = password

                            if (fn.isBlank() || ln.isBlank() || d.isBlank() || e.isBlank() || pw.isBlank()) {
                                dialogMsg = "All fields are required."
                                return@Button
                            }
                            if (!nameValid(fn)) {
                                dialogMsg = "First name must be 3–30 characters."
                                return@Button
                            }
                            if (!nameValid(ln)) {
                                dialogMsg = "Family name must be 3–30 characters."
                                return@Button
                            }
                            if (!emailValid(e)) {
                                dialogMsg = "Please enter a valid email."
                                return@Button
                            }
                            if (pw.length < 6) {
                                dialogMsg = "Password must be at least 6 characters."
                                return@Button
                            }
                            if (store.userExists(e)) {
                                dialogMsg = "That email is already registered. Please log in."
                                return@Button
                            }

                            store.registerUser(
                                firstName = fn,
                                familyName = ln,
                                dob = d,
                                email = e,
                                password = pw
                            )

                            finish()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Create Account")
                    }

                    Spacer(Modifier.height(10.dp))

                    TextButton(onClick = { finish() }) { Text("Back") }
                }
            }
        }
    }
}
