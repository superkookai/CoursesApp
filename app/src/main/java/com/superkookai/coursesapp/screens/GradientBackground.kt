package com.superkookai.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.superkookai.coursesapp.R

@Composable
fun BackgroundGradient(modifier: Modifier) {
    Image(painter = painterResource(id = R.drawable.balloon),
        contentDescription = "background",
        contentScale = ContentScale.FillBounds,
        modifier = modifier.alpha(0.8f)
    )
}