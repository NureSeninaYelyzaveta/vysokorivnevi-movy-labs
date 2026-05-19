package com.example.coursecatalog

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class CourseAdapter(private val courses: List<Course>) :
    RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val title: TextView = itemView.findViewById(R.id.courseTitle)
        val description: TextView = itemView.findViewById(R.id.courseDescription)
        val status: TextView = itemView.findViewById(R.id.courseStatus)
        val enrollButton: Button = itemView.findViewById(R.id.enrollButton)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CourseViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_course, parent, false)

        return CourseViewHolder(view)
    }

    override fun getItemCount(): Int = courses.size

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {

        val course = courses[position]

        holder.title.text = course.title
        holder.description.text = course.description
        holder.status.text = "Статус: ${course.status}"

        // відкриття деталей курсу
        holder.itemView.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                CourseDetailsActivity::class.java
            )

            intent.putExtra("title", course.title)
            intent.putExtra("description", course.description)
            intent.putExtra("status", course.status)
            intent.putExtra("rating", course.rating)
            intent.putExtra("review", course.review)
            intent.putExtra("isEnrolled", course.enrolled)

            holder.itemView.context.startActivity(intent)
        }

        // запис на курс
        holder.enrollButton.setOnClickListener {

            course.enrolled = true
            course.status = "У процесі"

            holder.status.text = "Статус: ${course.status}"

            Toast.makeText(
                holder.itemView.context,
                "Ви записалися на курс",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
