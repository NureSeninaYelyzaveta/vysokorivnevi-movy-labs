package com.example.coursecatalog

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MyCoursesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CourseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_courses)

        recyclerView = findViewById(R.id.recyclerMyCourses)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = CourseAdapter(CourseRepository.getEnrolledCourses())
        recyclerView.adapter = adapter
    }
}