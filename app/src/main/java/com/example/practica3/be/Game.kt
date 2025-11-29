package com.example.practica3.be

class Game(private val questions: List<Question>) {
    var round: Int = 1
    var questionIndex: Int = 0
    private val roundQuestions = questions.shuffled().take(6)
    var correctCount = 0
    var wrongCount = 0

    fun getCurrentQuestion(): Question? =
        if (questionIndex < roundQuestions.size) roundQuestions[questionIndex] else null

    fun answerQuestion(selectedIndex: Int): Boolean {
        val correct = roundQuestions[questionIndex].correctAnswerIndex == selectedIndex
        if (correct) correctCount++ else wrongCount++
        questionIndex++
        return correct
    }

    fun isRoundOver() = questionIndex >= roundQuestions.size
    fun isGameOver() = false // opcional: si quieres más rondas
    fun nextRound() {
        round++
        questionIndex = 0
        correctCount = 0
        wrongCount = 0
    }

    fun getRoundScore() = correctCount
    fun getRoundErrors() = wrongCount
    fun getQuestionAt(index: Int): Question? {
        return if (index in 0 until roundQuestions.size) roundQuestions[index] else null
    }
}
