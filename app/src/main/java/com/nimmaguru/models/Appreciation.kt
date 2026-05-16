package com.nimmaguru.models

data class Appreciation(
    val id: Int,
    val guruId: Int,
    val guruName: String,
    val studentName: String,
    val message: String,
    val date: String,
    val skill: String
)
