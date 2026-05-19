package com.example.coursecatalog

object CourseRepository {

    val courses = mutableListOf(

        Course(
            title = "Android Development",
            description = "Створення мобільних додатків на Kotlin",
            status = "Не розпочато",
            enrolled = false,
            rating = 4.8f,
            review = "Дуже хороший курс для початківців"
        ),

        Course(
            title = "Web Development",
            description = "HTML, CSS, JavaScript та React",
            status = "Не розпочато",
            enrolled = false,
            rating = 4.6f,
            review = "Багато практики та прикладів"
        ),

        Course(
            title = "UI/UX Design",
            description = "Основи дизайну інтерфейсів",
            status = "Не розпочато",
            enrolled = false,
            rating = 4.7f,
            review = "Зручне пояснення матеріалу"
        )
    )

    fun getEnrolledCourses(): List<Course> {
        return courses.filter { it.enrolled }
    }
}