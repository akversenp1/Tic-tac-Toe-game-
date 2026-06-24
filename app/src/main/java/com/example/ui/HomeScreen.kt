package com.example.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToGame: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToLeaderboard: () -> Unit,
    onNavigateToFriends: () -> Unit,
    onNavigateToShop: () -> Unit,
    onNavigateToTournaments: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    
    val bgColor = Color(0xFF0F172A)
    val surfaceColor = Color(0xFF1E293B)
    val purple = Color(0xFF6B21A8)
    val pink = Color(0xFFEC4899)
    val orange = Color(0xFFF59E0B)
    val whiteAlpha5 = Color.White.copy(alpha = 0.05f)
    val whiteAlpha10 = Color.White.copy(alpha = 0.1f)
    val gradientBrush = Brush.linearGradient(listOf(purple, pink))
    val orangeGradientBrush = Brush.linearGradient(listOf(orange, pink))

    Scaffold(
        containerColor = bgColor,
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(Color(0xFF0F172A))
                    .border(1.dp, whiteAlpha5)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(icon = "🏠", label = "Home", isSelected = selectedTab == 0, gradientBrush = gradientBrush) { selectedTab = 0 }
                BottomNavItem(icon = "🏆", label = "Leader", isSelected = selectedTab == 1, gradientBrush = gradientBrush) { selectedTab = 1; onNavigateToLeaderboard() }
                BottomNavItem(icon = "👥", label = "Friends", isSelected = selectedTab == 2, gradientBrush = gradientBrush) { selectedTab = 2; onNavigateToFriends() }
                BottomNavItem(icon = "🎨", label = "Shop", isSelected = selectedTab == 3, gradientBrush = gradientBrush) { selectedTab = 3; onNavigateToShop() }
                BottomNavItem(icon = "👤", label = "Profile", isSelected = selectedTab == 4, gradientBrush = gradientBrush) { selectedTab = 4; onNavigateToProfile() }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(bgColor)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0F172A).copy(alpha = 0.5f))
                    .border(1.dp, whiteAlpha5)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(gradientBrush),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("XOXO", color = Color.White, fontWeight = FontWeight.Black, fontSize = 10.sp)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "दोस्ताना",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
                
                Box {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(surfaceColor)
                            .border(1.dp, whiteAlpha10, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🔔", fontSize = 18.sp)
                    }
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .align(Alignment.TopEnd)
                            .offset(x = (-4).dp, y = 4.dp)
                            .clip(CircleShape)
                            .background(Color.Red)
                            .border(2.dp, bgColor, CircleShape)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Profile & Balance
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(orangeGradientBrush)
                                .padding(2.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                                    .background(surfaceColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("👤", fontSize = 20.sp)
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("नमस्ते!", fontSize = 12.sp, color = Color(0xFF94A3B8), fontWeight = FontWeight.Medium)
                            Text("Rahul Sharma", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                    
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(surfaceColor.copy(alpha = 0.8f))
                            .border(1.dp, whiteAlpha5, CircleShape)
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("🪙", fontSize = 18.sp)
                        Text("1,250", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(orange),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("+", color = bgColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }

                // Hero Section
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(gradientBrush)
                        .padding(24.dp)
                ) {
                    Text(
                        text = "XOXO",
                        color = Color.White.copy(alpha = 0.2f),
                        fontSize = 96.sp,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 40.dp, y = (-20).dp)
                            .rotate(12f)
                            .scale(1.5f)
                    )
                    
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Text(
                            text = "दिल से खेलो,\nदोस्तों संग",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            lineHeight = 32.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.White)
                                .clickable { onNavigateToGame() }
                                .padding(horizontal = 32.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("PLAY NOW", color = purple, fontWeight = FontWeight.Black, fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("🎮", fontSize = 20.sp)
                        }
                    }
                }

                // Game Modes
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // VS AI
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(24.dp))
                            .background(surfaceColor.copy(alpha = 0.5f))
                            .border(1.dp, whiteAlpha5, RoundedCornerShape(24.dp))
                            .clickable { onNavigateToGame() }
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFF3B82F6).copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🤖", fontSize = 28.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("VS AI", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "CHALLENGE",
                            color = Color(0xFF60A5FA),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFF3B82F6).copy(alpha = 0.2f))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }

                    // VS FRIEND
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(24.dp))
                            .background(surfaceColor.copy(alpha = 0.5f))
                            .border(1.dp, whiteAlpha5, RoundedCornerShape(24.dp))
                            .clickable { onNavigateToGame() }
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(pink.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("👥", fontSize = 28.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("VS FRIEND", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "CREATE ROOM",
                            color = Color(0xFFF472B6),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(pink.copy(alpha = 0.2f))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                // Activity Feed
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF22C55E))
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("अभी-अभी", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Text("See All", color = Color(0xFF64748B), fontSize = 10.sp)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Item 1
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(whiteAlpha5)
                            .border(1.dp, whiteAlpha5, RoundedCornerShape(16.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(purple.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("👨‍💻", fontSize = 14.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Arjun beat Bot", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text("Hard Mode • 🏆", color = Color(0xFF64748B), fontSize = 10.sp)
                            }
                        }
                        Text("2m ago", color = Color(0xFF475569), fontSize = 10.sp)
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Item 2
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(whiteAlpha5)
                            .border(1.dp, whiteAlpha5, RoundedCornerShape(16.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF3B82F6).copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("👩‍🎨", fontSize = 14.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Priya vs Rohan", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text("Draw Match • 🤝", color = Color(0xFF64748B), fontSize = 10.sp)
                            }
                        }
                        Text("5m ago", color = Color(0xFF475569), fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavItem(icon: String, label: String, isSelected: Boolean, gradientBrush: Brush, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .alpha(if (isSelected) 1f else 0.4f)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (isSelected) gradientBrush else SolidColor(Color.Transparent)),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            label,
            color = if (isSelected) Color(0xFFEC4899) else Color.White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

