package com.example.medreminder

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Query("SELECT * FROM Medicine WHERE username = :username")
    fun getMedicinesForUser(
        username: String
    ): Flow<List<Medicine>>

    @Insert
    suspend fun insertUser(
        user: User
    )

    @Query(
        "SELECT * FROM User WHERE username = :username AND password = :password"
    )
    suspend fun login(
        username: String,
        password: String
    ): User?

    @Insert
    suspend fun insertMedicine(
        medicine: Medicine
    )

    @Query("SELECT * FROM Medicine")
    fun getAllMedicines(): Flow<List<Medicine>>

    @Query("DELETE FROM Medicine WHERE id = :medicineId")
    suspend fun deleteMedicine(
        medicineId: Int
    )
}

