package com.superkookai.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.superkookai.coursesapp.R

@Composable
fun ProfileImage(modifier: Modifier) {
    Image(painter = painterResource(id = R.drawable.profile),
        contentDescription = "profile",
        modifier = modifier
            .padding(start = 16.dp)
            .clip(CircleShape)
            .size(42.dp)
    )
}

@Composable
fun NotificationImage(modifier: Modifier) {
    Image(painter = painterResource(id = R.drawable.notification),
        contentDescription = "notification",
        modifier = modifier
            .padding(end = 16.dp)
            .clip(CircleShape)
            .size(42.dp)
    )
}