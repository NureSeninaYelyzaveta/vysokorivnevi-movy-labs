package com.example.coursecatalog

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CourseDetailsActivity : AppCompatActivity() {

    private var courseIndex: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_course_details)

        val title = findViewById<TextView>(R.id.detailsTitle)
        val description = findViewById<TextView>(R.id.detailsDescription)
        val status = findViewById<TextView>(R.id.detailsStatus)

        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val reviewEditText = findViewById<EditText>(R.id.reviewEditText)

        val saveReviewButton = findViewById<Button>(R.id.saveReviewButton)
        val completeCourseButton = findViewById<Button>(R.id.completeCourseButton)


        val courseTitle = intent.getStringExtra("title")
        val courseDescription = intent.getStringExtra("description")
        val courseStatus = intent.getStringExtra("status")
        val courseRating = intent.getFloatExtra("rating", 0f)
        val courseReview = intent.getStringExtra("review")


        val course = CourseRepository.courses.find { it.title == courseTitle }

        if (course == null) {
            Toast.makeText(this, "Курс не найден", Toast.LENGTH_SHORT).show()
            finish()
            return
        }


        title.text = course.title
        description.text = course.description
        status.text = "Статус: ${course.status}"

        ratingBar.rating = course.rating
        reviewEditText.setText(course.review)


        saveReviewButton.setOnClickListener {
            course.review = reviewEditText.text.toString()
            course.rating = ratingBar.rating

            Toast.makeText(this, "Відгук збережено", Toast.LENGTH_SHORT).show()
        }


        completeCourseButton.setOnClickListener {
            course.status = "Завершено"

            status.text = "Статус: ${course.status}"

            Toast.makeText(this, "Курс завершено", Toast.LENGTH_SHORT).show()
        }
    }
}