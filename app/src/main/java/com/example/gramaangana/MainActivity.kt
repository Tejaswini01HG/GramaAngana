package com.example.gramaangana

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>

    private val bookingList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = findViewById<EditText>(R.id.name)
        val date = findViewById<EditText>(R.id.date)
        val purpose = findViewById<EditText>(R.id.purpose)

        val button = findViewById<Button>(R.id.bookBtn)
        val openWebsite = findViewById<Button>(R.id.websiteBtn)

        listView = findViewById(R.id.listView)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, bookingList)
        listView.adapter = adapter

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "grama-db"
        ).build()

        loadBookings()

        button.setOnClickListener {

            val userName = name.text.toString().trim()
            val bookingDate = date.text.toString().trim()
            val bookingPurpose = purpose.text.toString().trim()

            if (userName.isEmpty() || bookingDate.isEmpty() || bookingPurpose.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {

                val count = db.bookingDao().checkBooking(bookingDate)

                runOnUiThread {

                    if (count > 0) {
                        Toast.makeText(
                            this@MainActivity,
                            "Slot already booked!",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {

                        lifecycleScope.launch {
                            db.bookingDao().insertBooking(
                                Booking(
                                    name = userName,
                                    date = bookingDate,
                                    purpose = bookingPurpose
                                )
                            )

                            loadBookings()

                            runOnUiThread {
                                Toast.makeText(
                                    this@MainActivity,
                                    "Booking Successful",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                }
            }
        }

        openWebsite.setOnClickListener {
            startActivity(Intent(this, WebViewActivity::class.java))
        }
    }

    private fun loadBookings() {
        lifecycleScope.launch {

            val data = db.bookingDao().getAllBookings()

            bookingList.clear()

            data.forEach {
                bookingList.add(
                    "${it.name} | ${it.date} | ${it.purpose}"
                )
            }

            runOnUiThread {
                adapter.notifyDataSetChanged()
            }
        }
    }
}
