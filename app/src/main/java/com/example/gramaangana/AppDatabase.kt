package com.example.gramaangana

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Booking::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}