package com.example.coursecatalog

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CourseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initRecyclerView()
        setupButtons()
    }

    private fun initRecyclerView() {
        recyclerView = findViewById(R.id.recyclerViewCourses)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = CourseAdapter(CourseRepository.courses)
        recyclerView.adapter = adapter
    }

    private fun setupButtons() {
        val myCoursesButton = findViewById<Button>(R.id.openMyCourses)

        myCoursesButton.setOnClickListener {
            startActivity(
                Intent(this, MyCoursesActivity::class.java)
            )
        }
    }

    override fun onResume() {
        super.onResume()


        adapter.notifyDataSetChanged()
    }
}