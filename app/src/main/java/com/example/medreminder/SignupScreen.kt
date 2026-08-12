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

@Composable
fun SignupScreen(

    onSignupSuccess: () -> Unit,

    onBackToLogin: () -> Unit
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
            .padding(20.dp),

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Create Account 📝",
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

                        db.userDao().insertUser(
                            User(
                                username = username,
                                password = password
                            )
                        )
                    }

                    Toast.makeText(
                        context,
                        "Signup Successful ✅",
                        Toast.LENGTH_SHORT
                    ).show()

                    onSignupSuccess()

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

            Text("Sign Up")
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(

            onClick = {

                onBackToLogin()
            }
        ) {

            Text("Already have account? Login")
        }
    }
}

