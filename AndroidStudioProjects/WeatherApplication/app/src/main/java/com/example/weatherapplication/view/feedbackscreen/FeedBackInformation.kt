package com.example.weatherapplication.view.feedbackscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun FeedBackInformation(
    img:Int,
    name:String

) {
    Column() {

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(90.dp)
//                .padding(top = 30.dp, start = 10.dp)
                .background(
                    color = Color.White.copy(alpha = 0.25f),
                    shape = CircleShape
                )
//                .padding(8.dp),
//            contentAlignment = Alignment.Center
        ) {

            Image(
                painter = painterResource(img),
                contentDescription = null,
                modifier = Modifier
                    .size(65.dp)
            )

        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = name,
            color = Color.White,
            fontSize = 14.sp,
            modifier = Modifier
                .padding(start=13.dp)
        )

    }
}
