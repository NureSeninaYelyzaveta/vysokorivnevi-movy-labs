package com.example.pz_2_application

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level1)

        val et1 = findViewById<EditText>(R.id.et1)
        val et2 = findViewById<EditText>(R.id.et2)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnSum = findViewById<Button>(R.id.btnSum)

        btnSum.setOnClickListener {

            val a = et1.text.toString().toDoubleOrNull() ?: 0.0
            val b = et2.text.toString().toDoubleOrNull() ?: 0.0

            tvResult.text = "Сума чисел: ${a + b}"
        }
    }
}