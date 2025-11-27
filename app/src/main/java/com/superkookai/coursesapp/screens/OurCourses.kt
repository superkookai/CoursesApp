package com.superkookai.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.AndroidFont
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.superkookai.coursesapp.R

@Composable
fun TextOurCourses(modifier: Modifier) {
    Text("New Courses",
        modifier = modifier,
        fontSize = 20.sp,
        color = Color.Black,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun AndroidCourseImage(modifier: Modifier) {
    Image(painter = painterResource(R.drawable.andriod),
        contentDescription = "Android Course",
        modifier = modifier.size(70.dp))
}

@Composable
fun JavaCourseImage(modifier: Modifier) {
    Image(painter = painterResource(R.drawable.java),
        contentDescription = "Java Course",
        modifier = modifier.size(70.dp))
}

@Composable
fun PythonCourseImage(modifier: Modifier) {
    Image(painter = painterResource(R.drawable.python),
        contentDescription = "Python Course",
        modifier = modifier.size(70.dp))
}

@Composable
fun AndroidText(modifier: Modifier) {
    Text("Android",
        modifier = modifier,
        fontSize = 18.sp,
        )
}

@Composable
fun JavaText(modifier: Modifier) {
    Text("Java",
        modifier = modifier,
        fontSize = 18.sp,
        )
}

@Composable
fun PythonText(modifier: Modifier) {
    Text("Python",
        modifier = modifier,
        fontSize = 18.sp,
        )
}