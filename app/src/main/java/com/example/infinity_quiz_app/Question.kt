package com.example.infinity_quiz_app

data class Question(
    val topic: String,
    val difficulty: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: String
)