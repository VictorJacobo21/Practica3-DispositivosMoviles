package com.example.practica3.be

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class QuestionDatabase(context: Context, fileName: String) {

    val questions: List<Question> = loadQuestions(context, fileName)

    fun getAllQuestions(): List<Question> = questions
    fun getRandomQuestion(): Question = questions.random()

    private fun loadQuestions(context: Context, fileName: String): List<Question> {
        val jsonText = context.assets.open(fileName).bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<Question>>() {}.type
        return Gson().fromJson(jsonText, type)
    }
}
