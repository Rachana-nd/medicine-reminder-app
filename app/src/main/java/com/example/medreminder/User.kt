package com.example.medreminder

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class User(

    @PrimaryKey
    val username: String,

    val password: String
)

