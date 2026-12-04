package com.lynk.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LynkScreen() }
    }
}

@Composable
fun LynkScreen() {
    val bg = Color(0xFF101322)
    val blue = Color(0xFF7565FF)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(bg)
                .padding(22.dp)
        ) {
            Text("LYNK", color = blue, fontSize = 32.sp,
                fontWeight = FontWeight.Bold)
            Text("Связь без границ", color = Color.LightGray)

            Spacer(Modifier.height(35.dp))
            Text("Ваши чаты", color = Color.White, fontSize = 25.sp)

            Spacer(Modifier.height(20.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF20263D)
                ),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("Добро пожаловать в Lynk!",
                        color = Color.White, fontSize = 18.sp)
                    Text("Здесь скоро появятся ваши переписки.",
                        color = Color.LightGray)
                }
            }
        }
    }
}
