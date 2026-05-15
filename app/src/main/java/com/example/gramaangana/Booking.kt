package com.example.gramaangana

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val date: String,
    val purpose: String
)