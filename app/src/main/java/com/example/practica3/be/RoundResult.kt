package com.example.practica3.be

import java.time.LocalDateTime

data class RoundResult(
    val dateTime: String,
    val correct: Int,
    val wrong: Int
)