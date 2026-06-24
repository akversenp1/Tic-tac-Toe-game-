package com.example.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(onNavigateBack: () -> Unit) {
    var board by remember { mutableStateOf(List(9) { "" }) }
    var xIsNext by remember { mutableStateOf(true) }
    var winner by remember { mutableStateOf<String?>(null) }
    
    val coroutineScope = rememberCoroutineScope()

    fun checkWinner(b: List<String>): String? {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6)
        )
        for (line in lines) {
            val (i, j, k) = line
            if (b[i].isNotEmpty() && b[i] == b[j] && b[i] == b[k]) {
                return b[i]
            }
        }
        if (b.none { it.isEmpty() }) return "Draw"
        return null
    }

    fun onCellClick(index: Int) {
        if (board[index].isNotEmpty() || winner != null) return
        
        val newBoard = board.toMutableList()
        newBoard[index] = if (xIsNext) "X" else "O"
        board = newBoard
        winner = checkWinner(board)
        xIsNext = !xIsNext
    }

    fun resetGame() {
        board = List(9) { "" }
        xIsNext = true
        winner = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("VS AI Mode", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Player info row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                PlayerCard(name = "आप", mark = "X", isActive = xIsNext && winner == null, color = Color(0xFF00E5FF))
                Text("VS", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                PlayerCard(name = "AI", mark = "O", isActive = !xIsNext && winner == null, color = Color(0xFFFF007F))
            }
            
            Spacer(modifier = Modifier.height(48.dp))

            // Game Board
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    for (row in 0 until 3) {
                        Row {
                            for (col in 0 until 3) {
                                val index = row * 3 + col
                                Box(
                                    modifier = Modifier
                                        .size(100.dp)
                                        .padding(4.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(MaterialTheme.colorScheme.background)
                                        .clickable { onCellClick(index) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    val mark = board[index]
                                    if (mark.isNotEmpty()) {
                                        Text(
                                            text = mark,
                                            fontSize = 64.sp,
                                            fontWeight = FontWeight.Black,
                                            color = if (mark == "X") Color(0xFF00E5FF) else Color(0xFFFF007F)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            if (winner != null) {
                val resultText = if (winner == "Draw") "🤝 मैच ड्रॉ! 🤝" else "🎉 $winner जीत गया! 🎉"
                Text(
                    text = resultText,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { resetGame() }) {
                    Text("🔄 Rematch")
                }
            }
        }
    }
}

@Composable
fun PlayerCard(name: String, mark: String, isActive: Boolean, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(if (isActive) color.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface),
            contentAlignment = Alignment.Center
        ) {
            Text(mark, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(name, fontWeight = FontWeight.Bold)
    }
}
