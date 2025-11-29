package com.example.practica3.be

data class Question (
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)