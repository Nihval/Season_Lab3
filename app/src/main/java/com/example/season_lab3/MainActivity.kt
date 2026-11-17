
package com.example.rowcoldemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.season_lab3.ui.theme.Season_Lab3Theme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Season_Lab3Theme{
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var number by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("Здесь появится результат") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF4F5F8)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Времена года",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF263238)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Вариант 6",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Введите номер времени года:",
                    fontSize = 15.sp,
                    lineHeight = 24.sp
                )
            }

            OutlinedTextField(
                value = number,
                onValueChange = { number = it },
                label = { Text("Номер времени года") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Button(
                onClick = {
                    result = calculateSeason(number)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Определить время года")
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFFE3F2FD),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Результат",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1565C0)
                )

                Text(
                    text = result,
                    fontSize = 17.sp,
                    color = Color(0xFF263238)
                )
            }
        }
    }
}

fun calculateSeason(input: String): String {
    val number = input.trim()

    return when (number) {
        "1" -> "Зима"
        "2" -> "Весна"
        "3" -> "Лето"
        "4" -> "Осень"
        "Image" -> "Картинка!"
        else -> "Ошибка! Введите число от 1 до 4."
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    Season_Lab3Theme() {
        MainScreen()
    }
}