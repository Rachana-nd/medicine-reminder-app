package com.example.medreminder

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.compose.foundation.background

@Composable
fun LoginScreen(

    onLoginSuccess: () -> Unit,

    onGoToSignup: () -> Unit
) {

    var username by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Login 🔐",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(

            value = username,

            onValueChange = {
                username = it
            },

            label = {
                Text("Username")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            value = password,

            onValueChange = {
                password = it
            },

            label = {
                Text("Password")
            },

            visualTransformation =
                PasswordVisualTransformation(),

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(

            onClick = {

                if (
                    username.isNotEmpty() &&
                    password.isNotEmpty()
                ) {

                    val db =
                        AppDatabase.getDatabase(context)

                    CoroutineScope(Dispatchers.IO).launch {

                        val user =
                            db.userDao().login(
                                username,
                                password
                            )

                        if (user != null) {

                            CoroutineScope(
                                Dispatchers.Main
                            ).launch {

                                Toast.makeText(
                                    context,
                                    "Login Successful ✅",
                                    Toast.LENGTH_SHORT
                                ).show()

                                UserSession.currentUsername = username
                                onLoginSuccess()
                            }

                        } else {

                            CoroutineScope(
                                Dispatchers.Main
                            ).launch {

                                Toast.makeText(
                                    context,
                                    "Invalid Username or Password ❌",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }

                } else {

                    Toast.makeText(
                        context,
                        "Enter all details",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Login")
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(

            onClick = {

                onGoToSignup()
            }
        ) {

            Text("Create New Account")
        }
    }
}