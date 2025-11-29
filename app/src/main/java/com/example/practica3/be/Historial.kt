package com.example.practica3.be

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File

class Historial {
    private val FILE_NAME = "rounds.json"

    fun readRounds(context: Context): MutableList<RoundResult> {
        val file = File(context.filesDir, FILE_NAME)
        if (!file.exists()) return mutableListOf()
        val json = file.readText()
        val type = object : TypeToken<MutableList<RoundResult>>() {}.type
        return Gson().fromJson(json, type)
    }

    fun saveRound(context: Context, roundResult: RoundResult) {
        val rounds = readRounds(context)
        rounds.add(roundResult)
        val json = Gson().toJson(rounds)
        val file = File(context.filesDir, FILE_NAME)
        file.writeText(json)
    }

}