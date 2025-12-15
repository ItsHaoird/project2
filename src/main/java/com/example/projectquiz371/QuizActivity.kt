package com.example.projectquiz371

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projectquiz371.data.StatsStore
import com.example.projectquiz371.model.Question
import com.example.projectquiz371.model.QuestionType

class QuizActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val email = intent.getStringExtra("email") ?: ""
        val statsStore = StatsStore(this)

        // 5 questions (single + multi-answer included)
        val questions = listOf(
            Question(
                id = 1,
                prompt = "Which planet is known as the Red Planet?",
                type = QuestionType.SINGLE_CHOICE,
                options = listOf("Earth", "Mars", "Jupiter", "Venus"),
                correctSingleIndex = 1
            ),
            Question(
                id = 2,
                prompt = "Select ALL prime numbers:",
                type = QuestionType.MULTI_ANSWER,
                options = listOf("2", "3", "4", "5"),
                correctMultiIndices = setOf(0, 1, 3)
            ),
            Question(
                id = 3,
                prompt = "Android apps are primarily written in:",
                type = QuestionType.SINGLE_CHOICE,
                options = listOf("Kotlin", "Swift", "Ruby", "Go"),
                correctSingleIndex = 0
            ),
            Question(
                id = 4,
                prompt = "Select ALL programming paradigms:",
                type = QuestionType.MULTI_ANSWER,
                options = listOf("OOP", "Functional", "Procedural", "Photosynthesis"),
                correctMultiIndices = setOf(0, 1, 2)
            ),
            Question(
                id = 5,
                prompt = "CPU stands for:",
                type = QuestionType.SINGLE_CHOICE,
                options = listOf(
                    "Central Processing Unit",
                    "Computer Personal Unit",
                    "Central Power Utility",
                    "Control Program Usage"
                ),
                correctSingleIndex = 0
            )
        )

        setContent {
            MaterialTheme {
                QuizScreen(
                    email = email,
                    questions = questions,
                    onFinish = { score, secondsLeft ->
                        // Save history (key-value) + move to results
                        statsStore.appendResult(email, score, questions.size, secondsLeft)

                        startActivity(
                            Intent(this@QuizActivity, ResultActivity::class.java).apply {
                                putExtra("email", email)
                                putExtra("score", score)
                                putExtra("total", questions.size)
                                putExtra("secondsLeft", secondsLeft)
                            }
                        )
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
private fun QuizScreen(
    email: String,
    questions: List<Question>,
    onFinish: (score: Int, secondsLeft: Int) -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }

    // store answers (requirement)
    val storedAnswers = remember { mutableStateListOf<String>() }

    // timer: 60 seconds
    var secondsLeft by remember { mutableIntStateOf(60) }
    val timer = remember {
        object : CountDownTimer(60_000, 1_000) {
            override fun onTick(millisUntilFinished: Long) {
                secondsLeft = (millisUntilFinished / 1000).toInt()
            }
            override fun onFinish() {
                onFinish(score, 0)
            }
        }
    }
    LaunchedEffect(Unit) { timer.start() }
    DisposableEffect(Unit) { onDispose { timer.cancel() } }

    val q = questions[index]

    // selection state per question
    var selectedSingle by remember(q.id) { mutableIntStateOf(-1) }
    val selectedMulti = remember(q.id) { mutableStateMapOf<Int, Boolean>() }

    // confirmation dialog
    var showConfirm by remember { mutableStateOf(false) }
    var confirmText by remember { mutableStateOf("") }
    var pendingCorrect by remember { mutableStateOf(false) }

    fun summary(): String = when (q.type) {
        QuestionType.SINGLE_CHOICE ->
            if (selectedSingle >= 0) q.options[selectedSingle] else ""
        QuestionType.MULTI_ANSWER -> {
            val picks = selectedMulti.filter { it.value }.keys.sorted()
            picks.joinToString { q.options[it] }
        }
    }

    fun isCorrect(): Boolean = when (q.type) {
        QuestionType.SINGLE_CHOICE ->
            selectedSingle == q.correctSingleIndex
        QuestionType.MULTI_ANSWER ->
            selectedMulti.filter { it.value }.keys.toSet() == q.correctMultiIndices
    }

    fun next() {
        if (index == questions.lastIndex) {
            timer.cancel()
            onFinish(score, secondsLeft)
        } else {
            index += 1
        }
    }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Answer") },
            text = { Text(confirmText) },
            confirmButton = {
                TextButton(onClick = {
                    showConfirm = false
                    storedAnswers.add("Q${q.id}: ${summary()}")
                    if (pendingCorrect) score += 1
                    next()
                }) { Text("Confirm") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirm = false }) { Text("Change") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .widthIn(max = 700.dp)
    ) {
        Text("Player: $email", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(6.dp))

        LinearProgressIndicator(
            progress = (index + 1) / questions.size.toFloat(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))
        Text("Time left: ${secondsLeft}s", style = MaterialTheme.typography.titleMedium)

        Spacer(Modifier.height(16.dp))
        Text("Question ${index + 1}/${questions.size}", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text(q.prompt, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))

        when (q.type) {
            QuestionType.SINGLE_CHOICE -> {
                q.options.forEachIndexed { i, opt ->
                    Row(Modifier.fillMaxWidth()) {
                        RadioButton(
                            selected = selectedSingle == i,
                            onClick = { selectedSingle = i }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(opt, modifier = Modifier.padding(top = 12.dp))
                    }
                }
            }
            QuestionType.MULTI_ANSWER -> {
                q.options.forEachIndexed { i, opt ->
                    val checked = selectedMulti[i] ?: false
                    Row(Modifier.fillMaxWidth()) {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { selectedMulti[i] = it }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(opt, modifier = Modifier.padding(top = 12.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                val s = summary()
                if (s.isBlank()) return@Button
                pendingCorrect = isCorrect()
                confirmText = "Your answer:\n$s\n\nSubmit?"
                showConfirm = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit Answer")
        }
    }
}
