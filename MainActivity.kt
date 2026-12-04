package com.lynk.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090B18)
private val Panel = Color(0xFF14172A)
private val Muted = Color(0xFF9298B8)
private val Purple = Color(0xFF792BFF)
private val Blue = Color(0xFF24A8FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LynkApp() }
    }
}

data class Chat(val name: String, val message: String, val time: String, val unread: Int, val icon: String)

@Composable
fun LynkApp() {
    var selected by remember { mutableStateOf("Чаты") }
    var openedChat by remember { mutableStateOf<String?>(null) }
    val chats = listOf(
        Chat("Мои заметки", "Здесь можно хранить важные сообщения", "14:26", 0, "★"),
        Chat("Друзья", "Отлично! 👍", "14:25", 3, "👥"),
        Chat("Lynk Канал", "Новые возможности в Lynk!", "14:20", 5, "✈"),
        Chat("Анна", "Хорошо, увидимся 😊", "14:12", 0, "А"),
        Chat("Группа Проект", "Файл: project.zip", "13:50", 7, "💻"),
        Chat("Игорь", "Давай позже", "13:40", 0, "И"),
        Chat("Новости", "Новый релиз Lynk v1.0", "12:30", 1, "✦"),
        Chat("Семья ❤️", "Прекрасно! ❤️", "11:58", 0, "♥")
    )
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Purple,
        onBackground = Color.White, onSurface = Color.White
    )) {
        if (openedChat != null) {
            ChatScreen(name = openedChat!!, onBack = { openedChat = null })
        } else {
            Column(Modifier.fillMaxSize().background(Bg)) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Menu, null, tint = Color.White)
                    Spacer(Modifier.width(18.dp))
                    Text("Lynk", fontSize = 29.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Icon(Icons.Default.Search, null, tint = Color.White)
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                    listOf("Чаты", "Каналы", "Звонки").forEach {
                        val active = selected == it
                        Text(
                            it, color = if (active) Color.White else Muted,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.clip(RoundedCornerShape(24.dp))
                                .background(if (active) Purple.copy(alpha = .35f) else Color.Transparent)
                                .clickable { selected = it }.padding(horizontal = 20.dp, vertical = 12.dp)
                        )
                    }
                }
                HorizontalDivider(color = Color(0xFF272B43))
                if (selected == "Чаты") {
                    LazyColumn(Modifier.weight(1f)) {
                        items(chats) { chat ->
                            Row(
                                Modifier.fillMaxWidth().clickable { openedChat = chat.name }
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    Modifier.size(54.dp).clip(CircleShape)
                                        .background(Brush.linearGradient(listOf(Purple, Blue))),
                                    contentAlignment = Alignment.Center
                                ) { Text(chat.icon, fontSize = 23.sp, fontWeight = FontWeight.Bold) }
                                Spacer(Modifier.width(14.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(chat.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Spacer(Modifier.height(4.dp))
                                    Text(chat.message, color = Muted, fontSize = 13.sp, maxLines = 1)
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(chat.time, color = Muted, fontSize = 11.sp)
                                    if (chat.unread > 0) {
                                        Spacer(Modifier.height(6.dp))
                                        Box(Modifier.clip(CircleShape).background(Purple).padding(horizontal = 8.dp, vertical = 3.dp)) {
                                            Text("${chat.unread}", fontSize = 11.sp, color = Color.White)
                                        }
                                    }
                                }
                            }
                            HorizontalDivider(color = Color(0xFF20243A), modifier = Modifier.padding(start = 84.dp))
                        }
                    }
                } else {
                    Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("Раздел «$selected» добавим следующим этапом", color = Muted)
                    }
                }
                Row(
                    Modifier.fillMaxWidth().background(Panel).padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    listOf("Чаты" to Icons.Default.Chat, "Контакты" to Icons.Default.People,
                        "Звонки" to Icons.Default.Call, "Профиль" to Icons.Default.Person).forEach { (label, icon) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable { selected = label }.padding(horizontal = 8.dp)) {
                            Icon(icon, null, tint = if (selected == label) Purple else Muted)
                            Text(label, color = if (selected == label) Purple else Muted, fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatScreen(name: String, onBack: () -> Unit) {
    var message by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Bg)) {
        Row(Modifier.fillMaxWidth().background(Panel).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.ArrowBack, null, tint = Color.White, modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.width(18.dp))
            Column(Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("демо-чат", color = Muted, fontSize = 12.sp)
            }
            Icon(Icons.Default.Call, null, tint = Muted)
        }
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text("Здесь будут сообщения", color = Muted)
        }
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = message, onValueChange = { message = it },
                modifier = Modifier.weight(1f), placeholder = { Text("Сообщение…") },
                shape = RoundedCornerShape(26.dp), singleLine = true
            )
            Spacer(Modifier.width(8.dp))
            IconButton(onClick = { message = "" }) {
                Icon(Icons.Default.Send, null, tint = Purple)
            }
        }
    }
}
