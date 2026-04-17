package com.example.percobaaanawal

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.draw.clip

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "KomikApp",
            fontSize = 24.sp
        )

        Text(
            text = "Baca komik favorit kamu kapan saja",
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(16.dp))
                .clickable {
                    navController.navigate("detail")
                }
        ) {
            Image(
                painter = painterResource(id = R.drawable.gambar_1),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {

                Text(
                    text = "Return of the Sword"+
                            "Master 2",
                    color = Color.White,
                    fontSize = 25.sp
                )

                Text(
                    text = "penebusan bertarung, perjalanan pahlawan",
                    color = Color.White,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row {

                    Button(
                        onClick = {
                            navController.navigate("detail")
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White
                        )
                    ) {
                        Text("Baca sekarang", color = Color.Black)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    OutlinedButton(
                        onClick = {}
                    ) {
                        Text("Difavoritkan", color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Pilihan terbaik untukmu",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        val komikList = listOf(
            Triple(R.drawable.gambar_1, "The Reborn Young Lord", "Lord is an Assassin"),
            Triple(R.drawable.gambar_2, "Killer Peter", null),
            Triple(R.drawable.gambar_1, "The Real Lesson", null)
        )


        LazyRow {
            items(komikList) { item ->

                Column(
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .width(100.dp)
                ) {

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(140.dp)
                            .clickable {
                                navController.navigate("detail")
                            }
                    ) {
                        Image(
                            painter = painterResource(id = item.first),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = item.second,
                    )
                        item.third?.let {
                            Text(
                                text = it,
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                        }

                }
            }

        }
    }
}


