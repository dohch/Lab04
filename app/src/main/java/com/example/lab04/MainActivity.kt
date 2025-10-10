package com.example.lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab04.ui.theme.Lab04Theme
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab04Theme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var feedbackData by remember { mutableStateOf<FeedbackData?>(null) }

    NavHost(navController = navController, startDestination = "form") {
        composable("form") {
            EmotionFormScreen(
                onSubmit = { feedback ->
                    feedbackData = feedback
                    navController.navigate("feedback")
                }
            )
        }
        composable("feedback") {
            feedbackData?.let {
                FeedbackScreen(feedback = it) {
                    navController.popBackStack() // volver al formulario
                }
            }
        }
    }
}

// 📦 Modelo de datos
data class FeedbackData(
    val name: String,
    val age: String,
    val emotion: String,
    val comment: String,
    val message: String,
    val date: String
)

@Composable
fun EmotionFormScreen(
    modifier: Modifier = Modifier,
    onSubmit: (FeedbackData) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var occupation by remember { mutableStateOf("") }
    var comment by remember { mutableStateOf("") }
    var selectedEmotion by remember { mutableStateOf("") }

    val emotions = listOf("Feliz 😊", "Triste 😢", "Ansioso 😰", "Relajado 😌", "Enojado 😠", "Motivado 💪")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_emotion),
            contentDescription = "Icono de emociones",
            modifier = Modifier
                .size(120.dp)
                .padding(bottom = 16.dp)
        )

        Text(
            text = "Formulario de Estado Emocional",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Campos del formulario
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre completo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = age,
                onValueChange = { age = it },
                label = { Text("Edad") },
                modifier = Modifier.weight(1f)
            )

            OutlinedTextField(
                value = occupation,
                onValueChange = { occupation = it },
                label = { Text("Ocupación") },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "¿Cómo te sientes hoy?", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(12.dp))

        Column {
            emotions.chunked(3).forEach { rowEmotions ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    rowEmotions.forEach { emotion ->
                        val isSelected = selectedEmotion == emotion
                        Button(
                            onClick = { selectedEmotion = emotion },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSelected)
                                    MaterialTheme.colorScheme.secondary
                                else
                                    MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier
                                .padding(4.dp)
                                .weight(1f)
                        ) {
                            Text(emotion)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = comment,
            onValueChange = { comment = it },
            label = { Text("¿Quieres compartir algo más?") },
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (name.isNotBlank() && selectedEmotion.isNotBlank()) {
                    val message = when {
                        selectedEmotion.contains("Feliz") -> "¡Excelente, $name! Mantén esa energía positiva. 🌞"
                        selectedEmotion.contains("Triste") -> "Lo siento, $name. Recuerda que puedes hablar con alguien cercano. ❤️"
                        selectedEmotion.contains("Ansioso") -> "Respira profundo, $name. Intenta relajarte unos minutos. 🌿"
                        selectedEmotion.contains("Relajado") -> "Genial, $name. Mantén esa calma durante el día. 🧘"
                        selectedEmotion.contains("Enojado") -> "Tómate un momento, $name. A veces alejarse un poco ayuda. ⚡"
                        selectedEmotion.contains("Motivado") -> "¡Perfecto, $name! Aprovecha esa motivación al máximo. 🚀"
                        else -> "Gracias por compartir cómo te sientes, $name."
                    }

                    val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

                    val feedback = FeedbackData(
                        name = name,
                        age = age,
                        emotion = selectedEmotion,
                        comment = comment,
                        message = message,
                        date = currentDate
                    )

                    onSubmit(feedback)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            )
        ) {
            Text("Enviar formulario")
        }
    }
}

@Composable
fun FeedbackScreen(feedback: FeedbackData, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Resumen de tu día",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("📅 Fecha: ${feedback.date}")
                Text("👤 Nombre: ${feedback.name}")
                if (feedback.age.isNotBlank()) Text("🎂 Edad: ${feedback.age}")
                Text("😌 Emoción: ${feedback.emotion}")
                if (feedback.comment.isNotBlank()) Text("🗣️ Comentario: ${feedback.comment}")
                Spacer(modifier = Modifier.height(12.dp))
                Text(feedback.message, style = MaterialTheme.typography.bodyLarge)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onBack) {
            Text("Volver al formulario")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewForm() {
    Lab04Theme {
        EmotionFormScreen(onSubmit = {})
    }
}
