package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitForm(
    name: String,
    onNameChange: (String) -> Unit,
    minutes: String,
    onMinutesChange: (String) -> Unit,
    category: String,
    onCategoryChange: (String) -> Unit,
    required: Boolean,
    onRequiredChange: (Boolean) -> Unit,
    daily: Boolean,
    onDailyChange: (Boolean) -> Unit,
    difficulty: Float,
    onDifficultyChange: (Float) -> Unit,
    onAddClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Новая привычка", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            // Поля ввода
            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                label = { Text("Название") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = minutes,
                onValueChange = onMinutesChange,
                label = { Text("Время (в минутах)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Категории
            Text("Категория:", fontSize = 14.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Здоровье", "Работа", "Отдых").forEach { cat ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = category == cat,
                            onClick = { onCategoryChange(cat) }
                        )
                        Text(cat, fontSize = 14.sp)
                    }
                }
            }

            // Checkbox и Switch
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = required, onCheckedChange = onRequiredChange)
                    Text("Обязательная", fontSize = 14.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Ежедневно", fontSize = 14.sp)
                    Switch(checked = daily, onCheckedChange = onDailyChange)
                }
            }

            // Слайдер сложности
            Text("Сложность: ${difficulty.toInt()}", fontSize = 14.sp)
            Slider(
                value = difficulty,
                onValueChange = onDifficultyChange,
                valueRange = 1f..5f,
                steps = 3 // 1, 2, 3, 4, 5
            )

            // Кнопка добавления
            Button(
                onClick = onAddClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Добавить в список")
            }
        }
    }
}