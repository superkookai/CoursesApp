package com.superkookai.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.superkookai.coursesapp.R

@Composable
fun WelcomeText(modifier: Modifier) {
    Text("Welcome Back!",
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        modifier = modifier
    )
}

@Composable
fun QuestionText(modifier: Modifier) {
    Text("What do you want to learn?",
        color = Color.White,
        modifier = modifier)
}

@Composable
fun JoinNowButton(modifier: Modifier, onClick: () -> Unit) {
    Button(onClick = onClick,
        modifier = modifier) {
        Text("Join Now!")
    }
}

@Composable
fun CoursesImage(modifier: Modifier) {
    Image(painter = painterResource(R.drawable.courses),
        contentDescription = "courses",
        modifier = modifier,
        contentScale = ContentScale.FillBounds
        )
}

