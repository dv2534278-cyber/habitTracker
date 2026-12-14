package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MyApplicationTheme { HabitScreen() } }
    }
}

@Composable
fun HabitScreen() {
    val habits = remember {
        mutableStateListOf(
            Habit(1, "Чтение", 30, "Образование"), Habit(2, "Программирование", 60, "Работа"),
            Habit(3, "Английский", 20, "Образование"), Habit(4, "Тренировка", 40, "Здоровье"),
            Habit(5, "Медитация", 10, "Отдых")
        )
    }
    var nextId by remember { mutableStateOf(6) }
    var showForm by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var minutes by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Здоровье") }
    var req by remember { mutableStateOf(false) }
    var daily by remember { mutableStateOf(false) }
    var diff by remember { mutableStateOf(1f) }
    var filter by remember { mutableStateOf("Все") }

    val done = habits.count { it.done }
    val pct = if (habits.isEmpty()) 0 else done * 100 / habits.size
    val displayed = when(filter) {
        "Выполненные" -> habits.filter { it.done }
        "Невыполненные" -> habits.filter { !it.done }
        else -> habits
    }

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Трекер привычек", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Выполнено сегодня")
            Text("$done из ${habits.size}", fontWeight = FontWeight.Bold)
        }

        Box(Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Text("$pct%", fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text("Прогресс", Modifier.align(Alignment.TopStart).padding(8.dp), fontSize = 14.sp)
        }

        Button(onClick = { showForm = !showForm }, modifier = Modifier.fillMaxWidth()) {
            Text(if (showForm) "Скрыть" else "Добавить")
        }

        if (showForm) {
            HabitForm(name, { name = it }, minutes, { minutes = it }, category, { category = it }, req, { req = it }, daily, { daily = it }, diff, { diff = it }) {
                if (name.isNotBlank() && (minutes.toIntOrNull() ?: 0) > 0) {
                    habits.add(Habit(nextId++, name, minutes.toInt(), category, req, daily, diff.toInt()))
                    name = ""; minutes = ""
                }
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Все", "Выполненные", "Невыполненные").forEach { f ->
                FilterChip(selected = filter == f, onClick = { filter = f }, label = { Text(f) })
            }
        }

        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(displayed, key = { it.id }) { habit ->
                HabitCard(
                    habit = habit,
                    onToggle = { habits[habits.indexOfFirst { it.id == habit.id }] =
                        habit.copy(done = !habit.done) },
                    onDelete = { habits.removeAll { it.id == habit.id } }
                )
            }
        }
    }
}