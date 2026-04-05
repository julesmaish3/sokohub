package com.example.sokohub.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sokohub.R
import com.example.sokohub.ui.theme.Scarlet3

@Composable
fun OnBoardingScreen(){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(

            painter = painterResource(R.drawable.img),
            contentDescription = "img",
            modifier = Modifier.size(200.dp)

            )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
             text ="Welcome to SokoHub!!!",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Cursive,
            color = Scarlet3

        )
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Shop Smarter",
            fontSize = 20.sp
        )


        Text(
            text = "Everywhere you go",
            fontSize = 20.sp






        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Discover a better way to shop with us.\n" +
                    "\n" +
                    "We believe online shopping should feel simple, exciting, and worth your time. That is why we bring together quality products, dependable service, and prices designed to give you real value every time you visit our store. Whether you are looking for everyday essentials, standout favorites, or something special for yourself or someone else, we are here to make your shopping experience smooth from start to finish.\n" +
                    "\n" +

                    "\n" +
                    "Thank you for choosing us. We look forward to serving you and helping you find exactly what you need.\n",

            fontSize = 20.sp


        )

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(Color.Red),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.width(350.dp)
        ) {
            Text(text = "Get Started")
        }














    }



}

























@Preview(showBackground = true)
@Composable
fun OnBoardingPreview(){
    OnBoardingScreen()


}