import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practica3.be.Game
import com.example.practica3.be.Question
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GameViewModel(private val questions: List<Question>) : ViewModel() {

    val game = Game(questions)

    var currentQuestion = mutableStateOf(game.getCurrentQuestion())
        private set
    var selectedIndex = mutableStateOf<Int?>(null)
        private set
    var message = mutableStateOf("")
        private set
    var showDialog = mutableStateOf(false)
        private set

    fun onOptionSelected(index: Int) {
        if (selectedIndex.value == null) {
            selectedIndex.value = index
            val correct = game.answerQuestion(index)
            message.value = if (correct) "Correcto!" else "Incorrecto"

            viewModelScope.launch {
                delay(1500)
                if (game.isRoundOver()) {
                    showDialog.value = true
                } else {
                    currentQuestion.value = game.getCurrentQuestion()
                    selectedIndex.value = null
                    message.value = ""
                }
            }
        }
    }

    fun nextRound() {
        game.nextRound()
        currentQuestion.value = game.getCurrentQuestion()
        selectedIndex.value = null
        message.value = ""
        showDialog.value = false
    }
}
