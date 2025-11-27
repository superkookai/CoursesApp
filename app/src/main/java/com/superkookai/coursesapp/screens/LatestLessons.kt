package com.superkookai.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.booleanResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.superkookai.coursesapp.R

@Composable
fun LatestLessonsText(modifier: Modifier) {
    Text("Latest Lessons",
        fontSize = 20.sp,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        modifier = modifier
    )
}

@Composable
fun SeeAllText(modifier: Modifier) {
    Text("See All",
        fontSize = 20.sp,
        color = Color.Blue,
        modifier = modifier)
}

@Composable
fun LessonCard(modifier: Modifier,
               lessonDateString: String = "Thur Nov 27 | 8:00 - 8.30 AM",
               painterRes: Int = R.drawable.datastructure,
               lessonTitleString: String = "Data Structure & Algorithms",
               lessonDescString: String = "A data structure is a specific method for storing, organizing, and managing data in a computer so that it can be used and accessed efficiently."
) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .wrapContentSize(Alignment.TopStart)
                .fillMaxHeight()
                .background(Color.White)
                .padding(bottom = 16.dp)
        ) {
            Spacer(modifier = Modifier.width(8.dp))

            ConstraintLayout(modifier = Modifier.fillMaxSize()) {
                val (lessonDate,timeImg,
                    lessonSchedule,lessonImg,
                    lessonTitle,lessonDesc) = createRefs()

                Text("Lesson Date",
                    color = Color.Gray,
                    modifier = Modifier.constrainAs(lessonDate){
                        top.linkTo(parent.top, margin = 16.dp)
                        start.linkTo(parent.start, margin = 24.dp)
                    })

                Image(painter = painterResource(R.drawable.time),
                    contentDescription = "time",
                    modifier = Modifier.constrainAs(timeImg){
                        top.linkTo(lessonDate.bottom, margin = 8.dp)
                        start.linkTo(lessonDate.start)
                    })

                Text(lessonDateString,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.constrainAs(lessonSchedule){
                        top.linkTo(timeImg.top)
                        start.linkTo(timeImg.end, margin = 4.dp)
                    })

                Image(painterResource(painterRes),
                    contentDescription = "data structure",
                    modifier = Modifier.constrainAs(lessonImg){
                        top.linkTo(timeImg.bottom, margin = 16.dp)
                        bottom.linkTo(parent.bottom, margin = 16.dp)
                        start.linkTo(timeImg.start)
                        height = Dimension.fillToConstraints
                    }.size(60.dp)
                )

                Text(lessonTitleString,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.constrainAs(lessonTitle){
                        top.linkTo(lessonImg.top)
                        start.linkTo(lessonImg.end, margin = 12.dp)
                    })

                Text(lessonDescString,
                    textAlign = TextAlign.Justify,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    modifier = Modifier.constrainAs(lessonDesc){
                        top.linkTo(lessonTitle.bottom, margin = 2.dp)
                        start.linkTo(lessonTitle.start)
                        end.linkTo(parent.end, margin = 8.dp)
                        width = Dimension.fillToConstraints
                    })
            }
        }
    }
}