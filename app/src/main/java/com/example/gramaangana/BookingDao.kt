package com.example.gramaangana

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface BookingDao {

    @Insert
    suspend fun insertBooking(booking: Booking)

    @Query("SELECT * FROM bookings")
    suspend fun getAllBookings(): List<Booking>

    @Query("SELECT COUNT(*) FROM bookings WHERE date = :date")
    suspend fun checkBooking(date: String): Int
}