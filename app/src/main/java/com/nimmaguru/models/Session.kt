package com.nimmaguru.models

data class Session(
    val id: Int,
    val guruId: Int,
    val guruName: String,
    val subject: String,
    val date: String,
    val time: String,
    val venue: String,
    val description: String,
    val maxStudents: Int,
    val enrolledStudents: Int
)
