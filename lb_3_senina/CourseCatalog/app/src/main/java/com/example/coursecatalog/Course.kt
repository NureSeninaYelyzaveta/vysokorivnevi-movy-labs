package com.example.coursecatalog

data class Course(
    val title: String,
    val description: String,

    var status: String = "Не розпочато",

    var enrolled: Boolean = false,

    var rating: Float = 0f,

    var review: String = ""
)