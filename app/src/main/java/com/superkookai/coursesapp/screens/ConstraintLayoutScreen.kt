package com.superkookai.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.ModifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.superkookai.coursesapp.R

@Composable
fun ContraintLayoutScreen() {
    ConstraintLayout(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        //references
        val (gradientBackground,
            profileImage,
            notificationImage,
            welcomeText,
            questionText,
            joinBtn,
            coursesImage,
            card,
            newCourses,
            andriodImg,
            javaImg,
            pythonImg,
            androidText,
            javaText,
            pythonText,
            ) = createRefs() //maximum is 16 refs

        val (latestLessons,
            seeAllText,
            lessonCard, lessonCard2) = createRefs()

        //Guideline - Background
        val horizontalGuideline1 = createGuidelineFromTop(450.dp)

        BackgroundGradient(modifier = Modifier.constrainAs(gradientBackground) {
            top.linkTo(parent.top)
            start.linkTo(parent.start)
            end.linkTo(parent.end)
            bottom.linkTo(horizontalGuideline1)
            width = Dimension.fillToConstraints
            height = Dimension.fillToConstraints
        })

        //Chains - Header
        val topGuideline = createGuidelineFromTop(50.dp)
        val startGuideline = createGuidelineFromStart(16.dp)
        val endGuideline = createGuidelineFromEnd(16.dp)
        createHorizontalChain(
            profileImage,notificationImage,
            chainStyle = ChainStyle.SpreadInside
        )

        ProfileImage(modifier = Modifier.constrainAs(profileImage){
            top.linkTo(topGuideline)
        })

        NotificationImage(modifier = Modifier.constrainAs(notificationImage){
            top.linkTo(profileImage.top)
            bottom.linkTo(profileImage.bottom)
        })

        //Middle Part
        WelcomeText(modifier = Modifier.constrainAs(welcomeText){
            top.linkTo(profileImage.bottom, margin = 22.dp)
            start.linkTo(startGuideline)
        })

        QuestionText(modifier = Modifier.constrainAs(questionText){
            top.linkTo(welcomeText.bottom, margin = 0.dp)
            start.linkTo(startGuideline)
        })

        JoinNowButton(modifier = Modifier.constrainAs(joinBtn) {
            top.linkTo(questionText.bottom, margin = 20.dp)
            start.linkTo(questionText.start)
            end.linkTo(questionText.end)
        }) {

        }

        CoursesImage(modifier = Modifier.constrainAs(coursesImage){
            bottom.linkTo(horizontalGuideline1, margin = 42.dp)
            end.linkTo(endGuideline)

            width = Dimension.value(220.dp)
            height = Dimension.value(120.dp)
        }
            .clip(RoundedCornerShape(corner = CornerSize(10.dp)))
        )

        //Card
        MyCard(modifier = Modifier.constrainAs(card){
            top.linkTo(horizontalGuideline1, margin = (-32).dp)
            start.linkTo(parent.start)
            end.linkTo(parent.end)
            bottom.linkTo(parent.bottom)
            width = Dimension.fillToConstraints
            height = Dimension.fillToConstraints
        })

        //Courses
        TextOurCourses(modifier = Modifier.constrainAs(newCourses){
            top.linkTo(card.top, margin = 24.dp)
            start.linkTo(card.start, margin = 16.dp)
        })

        AndroidCourseImage(modifier = Modifier.constrainAs(andriodImg){
            top.linkTo(newCourses.bottom, margin = 16.dp)

        })

        JavaCourseImage(modifier = Modifier.constrainAs(javaImg){
            top.linkTo(andriodImg.top)
            bottom.linkTo(andriodImg.bottom)
        })

        PythonCourseImage(modifier = Modifier.constrainAs(pythonImg){
            top.linkTo(andriodImg.top)
            bottom.linkTo(andriodImg.bottom)
        })

        createHorizontalChain(andriodImg, javaImg, pythonImg,
            chainStyle = ChainStyle.Spread)

        AndroidText(modifier = Modifier.constrainAs(androidText){
            top.linkTo(andriodImg.bottom, margin = 12.dp)
            start.linkTo(andriodImg.start)
            end.linkTo(andriodImg.end)
        })

        JavaText(modifier = Modifier.constrainAs(javaText){
            top.linkTo(javaImg.bottom, margin = 12.dp)
            start.linkTo(javaImg.start)
            end.linkTo(javaImg.end)
        })

        PythonText(modifier = Modifier.constrainAs(pythonText){
            top.linkTo(pythonImg.bottom, margin = 12.dp)
            start.linkTo(pythonImg.start)
            end.linkTo(pythonImg.end)
        })

        LatestLessonsText(modifier = Modifier.constrainAs(latestLessons){
            top.linkTo(androidText.bottom, margin = 30.dp)
            start.linkTo(startGuideline)
        })

        SeeAllText(modifier = Modifier.constrainAs(seeAllText){
            top.linkTo(latestLessons.top)
            end.linkTo(endGuideline)
        })

        LessonCard(modifier = Modifier.constrainAs(lessonCard){
            top.linkTo(latestLessons.bottom, margin = 16.dp)
            start.linkTo(latestLessons.start)
            end.linkTo(endGuideline)
            width = Dimension.fillToConstraints
            height = Dimension.wrapContent
        })

        LessonCard(modifier = Modifier.constrainAs(lessonCard2) {
            top.linkTo(lessonCard.bottom, margin = 16.dp)
            start.linkTo(lessonCard.start)
            end.linkTo(endGuideline)
            width = Dimension.fillToConstraints
            height = Dimension.wrapContent
        }.padding(bottom = 16.dp),
            lessonDateString = "Mon Dec 1 | 9:00 - 12.30 AM",
            lessonTitleString = "Android Beginner Course",
            lessonDescString = "To start your Android development journey, the best approach is to begin with the official, free courses provided by Google on the Android Developers site, which uses the recommended Kotlin language and Jetpack Compose toolkit",
            painterRes = R.drawable.andriod_course)

    }
}

