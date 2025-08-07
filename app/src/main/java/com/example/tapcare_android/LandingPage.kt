package com.example.tapcare_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tapcare_android.ui.theme.TapCareAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TapCareAndroidTheme {
                LandingPageContent()
            }
        }
    }
}

@Composable
fun LandingPageContent() {
    val emergencyRed = Color(0xFFDC143C)
    val emergencyWhite = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(emergencyWhite)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // Logo - White asterisk on red background
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(emergencyRed),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "*",
                color = emergencyWhite,
                fontSize = 60.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // App Title
        Text(
            text = "TapCare",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = emergencyRed,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Subtitle
        Text(
            text = "Emergency Response System\nfor Rizal High School",
            fontSize = 18.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            lineHeight = 24.sp
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Login Button
        Button(
            onClick = { /* Handle login */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = emergencyRed,
                contentColor = emergencyWhite
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "LOGIN",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Register Button
        OutlinedButton(
            onClick = { /* Handle register */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = emergencyRed
            ),
            border = BorderStroke(2.dp, emergencyRed),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "REGISTER",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Emergency Notice
        Text(
            text = "For immediate emergencies, call 911",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun LandingPagePreview() {
    TapCareAndroidTheme {
        LandingPageContent()
    }
}