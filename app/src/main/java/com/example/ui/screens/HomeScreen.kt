package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(language: String) {
    val searchPlaceholder = if (language == "kn") "ಉಪಕರಣ ಹುಡುಕಿ" else "Search equipment"
    val locationText = "Shivamogga, Karnataka"
    val categoriesTitle = if (language == "kn") "ಜನಪ್ರಿಯ ವಿಭಾಗಗಳು" else "Popular Categories"
    val nearbyTitle = if (language == "kn") "ಹತ್ತಿರದ ಉಪಕರಣಗಳು" else "Nearby Equipment"
    val viewAllText = if (language == "kn") "ಎಲ್ಲವನ್ನೂ ವೀಕ್ಷಿಸಿ" else "View All"

    val categories = listOf(
        Pair(if (language == "kn") "ಟ್ರಾಕ್ಟರ್" else "Tractor", "🚜"),
        Pair(if (language == "kn") "ಉಳುಮೆ" else "Tiller", "🌱"),
        Pair(if (language == "kn") "ಪಂಪ್" else "Pump", "💧")
    )

    Scaffold(
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(top = 24.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))
                                        .padding(6.dp)
                                ) {
                                    Text("🚜", fontSize = 16.sp)
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("KrushiRent", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                Text(" | ", style = MaterialTheme.typography.titleMedium, color = Color.LightGray)
                                Text("ಕೃಷಿRent", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("📍", fontSize = 12.sp)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(locationText, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            }
                        }
                        
                        Box(
                            modifier = Modifier
                                .border(1.dp, MaterialTheme.colorScheme.primaryContainer, CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                .clickable { /* Toggle language action would go here */ }
                        ) {
                            Text(if (language == "kn") "English" else "ಕನ್ನಡ", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    TextField(
                        value = "",
                        onValueChange = {},
                        placeholder = { Text(searchPlaceholder, style = MaterialTheme.typography.bodyMedium) },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = Color.Gray) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        )
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(categoriesTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(viewAllText, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    categories.forEach { (name, icon) ->
                        CategoryItem(name, icon, modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(nearbyTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFD1FAE5), RoundedCornerShape(16.dp)) // Emerald 100
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text("12 FOUND", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF065F46)) // Emerald 800
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(3) { index ->
                EquipmentCard(language, isVerified = index == 0)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun CategoryItem(name: String, icon: String, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(horizontal = 4.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(16.dp))
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                .clickable { }
        ) {
            Text(icon, fontSize = 28.sp)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(name, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun EquipmentCard(language: String, isVerified: Boolean = false) {
    val title = if (language == "kn") "ಮಹೀಂದ್ರ 575 DI XP Plus" else "Mahindra 575 DI XP Plus"
    val price = if (language == "kn") "₹2,500" else "₹2,500"
    val oldPrice = "₹2,800"
    val unit = if (language == "kn") "/ದಿನ" else "/day"
    val location = if (language == "kn") "2.4 ಕಿಮೀ ದೂರ • ಶಿವಮೊಗ್ಗ ಗ್ರಾಮೀಣ" else "2.4 km away • Shivamogga Rural"
    val bookText = if (language == "kn") "ಬುಕ್ ಮಾಡಿ" else "Book"

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            // Image Placeholder
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFF1F5F9)), // slate 100
                contentAlignment = Alignment.Center
            ) {
                Text("PHOTO", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF94A3B8)) // slate 400
                if (isVerified) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                            .background(Color(0xFF10B981), RoundedCornerShape(8.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text("VERIFIED", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Content
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, lineHeight = 18.sp)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(location, fontSize = 11.sp, color = Color.Gray)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        if (isVerified) {
                            Text(oldPrice, fontSize = 12.sp, color = Color.Gray, textDecoration = TextDecoration.LineThrough)
                        }
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(price, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(" $unit", fontSize = 10.sp, color = Color.Gray, modifier = Modifier.padding(bottom = 2.dp))
                        }
                    }
                    
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        modifier = Modifier.height(32.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text(bookText, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
