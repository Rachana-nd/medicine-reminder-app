package com.example.medreminder

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity

data class Medicine(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val username: String,

    val medicineName: String,
    val time1: String,
    val time2: String,
    val time3: String,
    val frequency: String,
    val duration: String,
    val foodInstruction: String
)

