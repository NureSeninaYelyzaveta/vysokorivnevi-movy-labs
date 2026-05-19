package com.example.pz_2_application

import android.os.Bundle
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CalendarActivity : AppCompatActivity() {

    private val events = mutableMapOf<String, MutableList<String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)

        val datePicker = findViewById<DatePicker>(R.id.datePicker)
        val etEvent = findViewById<EditText>(R.id.etEvent)
        val tvEvents = findViewById<TextView>(R.id.tvEvents)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        btnAdd.setOnClickListener {

            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1
            val year = datePicker.year

            val date = String.format("%02d.%02d.%d", day, month, year)

            val eventText = etEvent.text.toString().trim()

            if (eventText.isEmpty()) {
                Toast.makeText(this, "Введіть подію", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!events.containsKey(date)) {
                events[date] = mutableListOf()
            }

            events[date]?.add(eventText)

            val resultText = events.entries.joinToString("\n") {
                "📅 ${it.key}: ${it.value.joinToString(", ")}"
            }

            tvEvents.text = resultText
            etEvent.text.clear()
        }
    }
}