package com.nimmaguru.models

data class Guru(
    val id: Int,
    val name: String,
    val village: String,
    val street: String,
    val skills: List<String>,
    val qualification: String,
    val experience: String,
    val freeHours: String,
    val phone: String,
    val bio: String,
    val image: String,
    val rating: Float,
    val studentsHelped: Int,
    val appreciationCount: Int
)
