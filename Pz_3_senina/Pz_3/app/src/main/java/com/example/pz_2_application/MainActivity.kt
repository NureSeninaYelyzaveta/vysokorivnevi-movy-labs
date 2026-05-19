package com.example.pz_2_application

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLevel1 = findViewById<Button>(R.id.btnLevel1)
        val btnCalendar = findViewById<Button>(R.id.btnCalendar)

        btnLevel1.setOnClickListener {
            startActivity(Intent(this, Level1Activity::class.java))
        }

        btnCalendar.setOnClickListener {
            startActivity(Intent(this, CalendarActivity::class.java))
        }
    }
}