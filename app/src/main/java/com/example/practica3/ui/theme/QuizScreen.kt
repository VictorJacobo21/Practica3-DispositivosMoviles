package com.example.practica3.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun QuizScreen(
    round: Int,
    questionText: String,
    options: List<String>,
    onOptionSelected: (Int) -> Unit,
    selectedIndex: Int? = null,
    correctIndex: Int? = null,
    message: String = ""
) {
    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp
    val screenWidth = configuration.screenWidthDp

    val scale = (screenHeight / 800f).coerceIn(0.8f, 1.0f)

    val buttonHeight = (50 * scale).dp
    val paddingAll = (12 * scale).dp
    val roundFontSize = (22 * scale).sp
    val questionFontSize = (16 * scale).sp
    val optionFontSize = (14 * scale).sp
    val messageFontSize = (16 * scale).sp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingAll)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(paddingAll)
    ) {

        Text(
            text = "Ronda $round",
            fontSize = roundFontSize,
            color = MaterialTheme.colorScheme.primary
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Text(
                text = questionText,
                fontSize = questionFontSize,
                modifier = Modifier.padding(paddingAll)
            )
        }

        options.forEachIndexed { index, answer ->
            val backgroundColor = when {
                selectedIndex != null && correctIndex != null && index == correctIndex -> MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
                selectedIndex != null && index == selectedIndex && selectedIndex != correctIndex -> MaterialTheme.colorScheme.error.copy(alpha = 0.7f)
                else -> MaterialTheme.colorScheme.tertiaryContainer
            }

            Button(
                onClick = { onOptionSelected(index) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(buttonHeight),
                colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
            ) {
                Text(
                    text = "Respuesta ${index + 1}: $answer",
                    fontSize = optionFontSize,
                    color = Color.Black,
                )
            }
        }

        if (message.isNotEmpty()) {
            Text(
                text = message,
                fontSize = messageFontSize,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}


