package com.example.practica3

import GameViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practica3.be.Game
import com.example.practica3.be.Historial
import com.example.practica3.be.QuestionDatabase
import com.example.practica3.be.RoundResult
import com.example.practica3.ui.theme.GameViewModelFactory
import com.example.practica3.ui.theme.Practica3Theme
import com.example.practica3.ui.theme.QuizScreen
import java.time.LocalDateTime
import kotlin.math.round





class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val questionsDB = QuestionDatabase(this, "kotlin_questions.json")
        val questions = questionsDB.getAllQuestions()
        val factory = GameViewModelFactory(questions)

        setContent {
            Practica3Theme {
                var currentScreen by rememberSaveable { mutableStateOf("main") }
                val gameViewModel: GameViewModel = viewModel(factory = factory)

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    when (currentScreen) {
                                        "main" -> "Menú Principal"
                                        "game" -> "Juego"
                                        "scores" -> "Historial"
                                        else -> ""
                                    }
                                )
                            }
                        )
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            "main" -> MainScreen(
                                onStartGame = { currentScreen = "game" },
                                onViewScores = { currentScreen = "scores" }
                            )

                            "game" -> GameUI(
                                viewModel = gameViewModel,
                                onExit = { currentScreen = "main" }
                            )

                            "scores" -> ScoresScreen(
                                onExit = { currentScreen = "main" }
                            )
                        }
                    }
                }
            }
        }

    }
}
@Composable
fun GameUI(viewModel: GameViewModel, onExit: () -> Unit) {
    val currentQuestion by viewModel.currentQuestion
    val selectedIndex by viewModel.selectedIndex
    val message by viewModel.message
    val showDialog by viewModel.showDialog
    val context = LocalContext.current

    if (currentQuestion != null) {
        QuizScreen(
            round = viewModel.game.round,
            questionText = currentQuestion!!.text,
            options = currentQuestion!!.options,
            selectedIndex = selectedIndex,
            correctIndex = currentQuestion!!.correctAnswerIndex,
            message = message,
            onOptionSelected = { index ->
                viewModel.onOptionSelected(index)
            }
        )
    }

    if (showDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = {},
            title = { Text("Fin de la ronda ${viewModel.game.round}") },
            text = {
                Text(
                    "Aciertos: ${viewModel.game.correctCount}\n" +
                            "Errores: ${viewModel.game.wrongCount}"
                )
            },
            confirmButton = {
                Button(onClick = {
                    val roundResult = RoundResult(
                        dateTime = java.time.LocalDateTime.now().toString(),
                        correct = viewModel.game.correctCount,
                        wrong = viewModel.game.wrongCount
                    )
                    val historial = Historial()
                    historial.saveRound(context, roundResult)

                    viewModel.nextRound()

                    onExit()
                }) {
                    Text("Salir a inicio")
                }
            }
        )
    }
}


@Composable
fun MainScreen(onStartGame: () -> Unit, onViewScores: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = onStartGame,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("Iniciar Juego")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onViewScores,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("Ver Scores")
        }
    }
}


@Composable
fun ScoresScreen(onExit: () -> Unit) {
    val context = LocalContext.current
    val historial = Historial()
    val rounds: List<RoundResult> = historial.readRounds(context)

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onExit, modifier = Modifier.fillMaxWidth()) {
            Text("Volver")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (rounds.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No hay rondas jugadas aún")
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(rounds) { round ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Fecha: ${round.dateTime}", fontSize = 16.sp)
                            Text("Aciertos: ${round.correct}", fontSize = 16.sp)
                            Text("Errores: ${round.wrong}", fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
}