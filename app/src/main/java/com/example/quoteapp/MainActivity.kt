package com.example.quoteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuoteAppUI()
        }
    }
}

@Composable
fun QuoteAppUI() {

    val quotes = listOf(
        "Believe in yourself and all that you are.",
        "Push yourself, because no one else will do it for you.",
        "Success doesn’t come from what you do occasionally.",
        "Dream big and dare to fail.",
        "Stay positive, work hard, make it happen.",
        "Do something today that your future self will thank you for.",
        "Don’t stop until you’re proud."
    )

    var currentQuote by remember {
        mutableStateOf("Click below to get motivated ✨")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF667eea), Color(0xFF764ba2))
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Motivation Booster 💡",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = currentQuote,
                    fontSize = 18.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = {
                        currentQuote = quotes[Random.nextInt(quotes.size)]
                    },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Show Quote")
                }
            }
        }
    }
}