package com.example.medreminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onLogout: ()->Unit
) {

    var medicineName by remember { mutableStateOf("") }

    var time1 by remember { mutableStateOf("") }
    var time2 by remember { mutableStateOf("") }
    var time3 by remember { mutableStateOf("") }

    var duration by remember {
        mutableStateOf("")
    }

    var selectedFrequency by remember {
        mutableStateOf("Morning")
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    var selectedFoodOption by remember {
        mutableStateOf("After Food")
    }

    var foodExpanded by remember {
        mutableStateOf(false)
    }

    val medicineList = remember {
        mutableStateListOf<Medicine>()
    }

    val context = LocalContext.current

    val db = AppDatabase.getDatabase(context)

    LaunchedEffect(Unit) {

        db.userDao().getMedicinesForUser(
            UserSession.currentUsername
        )
            .collectLatest { medicines ->

                medicineList.clear()
                medicineList.addAll(medicines)
            }
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ){

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Medicine Reminder App 💊",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                onLogout()
            }
        ) {
            Text("Logout")
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(

            value = medicineName,

            onValueChange = {

                medicineName = it

                when {

                    it.lowercase().contains("vitamin") -> {

                        selectedFrequency = "Weekly Morning"
                        duration = "4 Weeks"
                        selectedFoodOption = "After Food"
                    }

                    it.lowercase().contains("dolo") -> {

                        selectedFrequency = "Morning & Night"
                        duration = "1 Day"
                        selectedFoodOption = "After Food"
                    }

                    it.lowercase().contains("antibiotic") -> {

                        selectedFrequency =
                            "Morning Afternoon Night"

                        duration = "7 Days"
                        selectedFoodOption = "Before Food"
                    }

                    else -> {

                        selectedFrequency = "Morning"
                        duration = "1 Day"
                        selectedFoodOption = "Any Time"
                    }
                }
            },

            label = {
                Text("Medicine Name")
            },

            textStyle = TextStyle(
                color = Color.Black
            ),

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            value = time1,

            onValueChange = {
                time1 = it
            },

            label = {

                Text(
                    if (
                        selectedFrequency ==
                        "Morning Afternoon Night"
                    )
                        "Morning Time"
                    else
                        "Enter Time 1"
                )
            },

            textStyle = TextStyle(
                color = Color.Black
            ),

            modifier = Modifier.fillMaxWidth()
        )

        if (
            selectedFrequency ==
            "Morning & Night"
            ||
            selectedFrequency ==
            "Morning Afternoon Night"
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(

                value = time2,

                onValueChange = {
                    time2 = it
                },

                label = {

                    Text(
                        if (
                            selectedFrequency ==
                            "Morning Afternoon Night"
                        )
                            "Afternoon Time"
                        else
                            "Night Time"
                    )
                },

                textStyle = TextStyle(
                    color = Color.Black
                ),

                modifier = Modifier.fillMaxWidth()
            )
        }

        if (
            selectedFrequency ==
            "Morning Afternoon Night"
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(

                value = time3,

                onValueChange = {
                    time3 = it
                },

                label = {
                    Text("Night Time")
                },

                textStyle = TextStyle(
                    color = Color.Black
                ),

                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(

            expanded = expanded,

            onExpandedChange = {
                expanded = !expanded
            }

        ) {

            OutlinedTextField(

                value = selectedFrequency,

                onValueChange = {},

                readOnly = true,

                label = {
                    Text("Schedule")
                },

                textStyle = TextStyle(
                    color = Color.Black
                ),

                trailingIcon = {

                    ExposedDropdownMenuDefaults
                        .TrailingIcon(
                            expanded = expanded
                        )
                },

                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(

                expanded = expanded,

                onDismissRequest = {
                    expanded = false
                }

            ) {

                listOf(
                    "Morning",
                    "Afternoon",
                    "Night",
                    "Morning & Night",
                    "Morning Afternoon Night",
                    "Weekly Morning"
                ).forEach { option ->

                    DropdownMenuItem(

                        text = {
                            Text(option)
                        },

                        onClick = {

                            selectedFrequency = option
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            value = duration,

            onValueChange = {
                duration = it
            },

            label = {
                Text("Duration")
            },

            textStyle = TextStyle(
                color = Color.Black
            ),

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(

            expanded = foodExpanded,

            onExpandedChange = {
                foodExpanded = !foodExpanded
            }

        ) {

            OutlinedTextField(

                value = selectedFoodOption,

                onValueChange = {},

                readOnly = true,

                label = {
                    Text("Food Instruction")
                },

                textStyle = TextStyle(
                    color = Color.Black
                ),

                trailingIcon = {

                    ExposedDropdownMenuDefaults
                        .TrailingIcon(
                            expanded = foodExpanded
                        )
                },

                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(

                expanded = foodExpanded,

                onDismissRequest = {
                    foodExpanded = false
                }

            ) {

                listOf(
                    "Before Food",
                    "After Food",
                    "Any Time"
                ).forEach { option ->

                    DropdownMenuItem(

                        text = {
                            Text(option)
                        },

                        onClick = {

                            selectedFoodOption = option
                            foodExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(

            onClick = {

                if (
                    medicineName.isNotEmpty() &&
                    time1.isNotEmpty()
                ) {

                    val medicine = Medicine(

                        username = UserSession.currentUsername,

                        medicineName = medicineName,
                        time1 = time1,
                        time2 = time2,
                        time3 = time3,
                        frequency = selectedFrequency,
                        duration = duration,
                        foodInstruction = selectedFoodOption
                    )

                    CoroutineScope(Dispatchers.IO).launch {

                        db.userDao().insertMedicine(medicine)
                    }

                    scheduleNotification(
                        context,
                        medicineName,
                        time1,
                        0
                    )

                    if (time2.isNotEmpty()) {

                        scheduleNotification(
                            context,
                            medicineName,
                            time2,
                            100
                        )
                    }

                    if (time3.isNotEmpty()) {

                        scheduleNotification(
                            context,
                            medicineName,
                            time3,
                            200
                        )
                    }

                    Toast.makeText(
                        context,
                        "Reminder Saved Successfully ✅",
                        Toast.LENGTH_SHORT
                    ).show()

                    medicineName = ""
                    time1 = ""
                    time2 = ""
                    time3 = ""
                    duration = ""
                    selectedFrequency = "Morning"
                    selectedFoodOption = "After Food"

                } else {

                    Toast.makeText(
                        context,
                        "Please enter medicine details",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text(text = "Save Medicine")
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Saved Medicines 📋",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(

            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)

        ) {

            items(medicineList) { medicine ->

                var isTaken by remember {
                    mutableStateOf(false)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),

                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Text(
                                text =
                                    "${medicine.medicineName}\n" +
                                            "${medicine.frequency}\n" +
                                            "${medicine.duration}\n" +
                                            "${medicine.foodInstruction}",

                                modifier = Modifier.weight(1f)
                            )

                            Button(

                                onClick = {

                                    CoroutineScope(Dispatchers.IO).launch {

                                        db.userDao().deleteMedicine(
                                            medicine.id
                                        )
                                    }
                                }

                            ) {

                                Text("Delete")
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row {

                            Checkbox(
                                checked = isTaken,

                                onCheckedChange = {

                                    isTaken = it

                                    if (isTaken) {

                                        AlarmReceiver.ringtone?.stop()
                                        AlarmReceiver.ringtone =null
                                    }
                                }
                            )

                            Text(
                                text = if (isTaken)
                                    "Medicine Taken ✅"
                                else
                                    "Mark as Taken"
                            )
                        }
                    }
                }
            }
        }
    }
}

fun scheduleNotification(
    context: Context,
    medicineName: String,
    time: String,
    requestCodeOffset: Int
) {

    val parts = time.split(":")

    if (parts.size != 2) return

    val hour = parts[0].toIntOrNull() ?: return
    val minute = parts[1].toIntOrNull() ?: return

    val alarmManager =
        context.getSystemService(
            Context.ALARM_SERVICE
        ) as AlarmManager

    repeat(3) { retry ->

        val calendar = Calendar.getInstance().apply {

            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)

            add(Calendar.MINUTE, retry * 5)

            if (before(Calendar.getInstance())) {
                add(Calendar.DAY_OF_MONTH, 1)
            }
        }

        val intent = Intent(
            context,
            AlarmReceiver::class.java
        ).apply {

            putExtra(
                "medicineName",
                medicineName
            )

            putExtra(
                "retryCount",
                retry
            )
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCodeOffset + retry + hour * 100 + minute,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )

        try {

            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                pendingIntent
            )

        } catch (e: SecurityException) {

            e.printStackTrace()
        }
    }
}