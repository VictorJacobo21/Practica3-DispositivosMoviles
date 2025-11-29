package com.example.practica3.ui.theme
import GameViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.practica3.be.Question

class GameViewModelFactory(private val questions: List<Question>) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GameViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return GameViewModel(questions) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
