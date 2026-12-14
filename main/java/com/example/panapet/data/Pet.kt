package com.example.panapet.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pets")
data class Pet(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val type: String,
    val age: Int,
    val gender: String,
    val city: String,
    val description: String,
    val vaccinated: Boolean,
    val photoUri: String = "",
    val status: String = "Үй іздейді",
    val ownerName: String,
    val phone: String,
    val email: String,
    val isFavorite: Boolean = false
)