package com.example.medreminder

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.core.app.ActivityCompat
import com.example.medreminder.ui.theme.MedicineReminderAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.POST_NOTIFICATIONS
                ),
                1
            )
        }

        setContent {

            MedicineReminderAppTheme {

                val openHome =
                    intent.getBooleanExtra(
                        "openHome",
                        false
                    )

                var currentScreen by remember {

                    mutableStateOf(

                        if (openHome)
                            "home"
                        else
                            "splash"
                    )
                }

                when (currentScreen) {

                    "splash" -> {

                        SplashScreen(

                            onSplashFinished = {

                                currentScreen = "login"
                            }
                        )
                    }

                    "login" -> {

                        LoginScreen(

                            onLoginSuccess = {

                                currentScreen = "home"
                            },

                            onGoToSignup = {

                                currentScreen = "signup"
                            }
                        )
                    }

                    "signup" -> {

                        SignupScreen(

                            onSignupSuccess = {

                                currentScreen = "login"
                            },

                            onBackToLogin = {

                                currentScreen = "login"
                            }
                        )
                    }

                    "home" -> {

                        HomeScreen(

                            onLogout = {

                                currentScreen = "login"
                            }
                        )
                    }
                }
            }
        }
    }
}