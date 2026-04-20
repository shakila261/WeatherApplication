package com.example.weatherapplication.view.searchscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun CityNames(
    cityName:String,
    seasonName:String,
    weatherImg:Int
) {


    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 15.dp)
    ) {
        Card(
            modifier = Modifier
//                .fillMaxWidth()
                .height(70.dp)
                .padding(end = 15.dp)
                .width(270.dp),
//                .height(80.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.15f)
            ))
        {

            Row(
                modifier = Modifier
                    .padding(top=16.dp,start=15.dp),
                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column{

                    Text(
                        text = cityName,
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = seasonName,
                        color = Color.White,
                        fontSize = 14.sp


                    )
                }



            }
        }

        Image(
            painter = painterResource(weatherImg),
            contentDescription = null,
            modifier = Modifier
                .size(110.dp)
//                        .align(Alignment.CenterEnd as Alignment.Vertical)
                .offset(y=(-20).dp)
                .align(Alignment.TopEnd)
//                        .padding(start=90.dp)
        )
    }
}
