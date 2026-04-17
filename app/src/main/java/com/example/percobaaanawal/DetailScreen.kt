package com.example.percobaaanawal

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DetailScreen(navController: NavController) {

    var favorite by remember { mutableStateOf(false) }
    var tab by remember { mutableStateOf("episode") }

    val mainKomik = Pair(R.drawable.gambar_1, "Return of the Sword Master 2")

    val serupaList = listOf(
        Pair(R.drawable.gambar_2, "One Piece"),
        Pair(R.drawable.gambar_3, "Bleach"),
        Pair(R.drawable.gambar_4, "Dragon Ball")
    )

    val rekomendasiList = listOf(
        Pair(R.drawable.gambar_5, "Solo Leveling"),
        Pair(R.drawable.gambar_6, "Jujutsu Kaisen"),
        Pair(R.drawable.gambar_7, "Demon Slayer")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(top = 40.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "←",
                fontSize = 20.sp,
                modifier = Modifier.clickable {
                    navController.popBackStack()
                }
            )

            Spacer(modifier = Modifier.weight(1f))

            OutlinedButton(
                onClick = { favorite = !favorite },
                shape = RoundedCornerShape(50)
            ) {
                Text(if (favorite) "✓ Favorit" else "+ Favorit")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = mainKomik.first),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("#1 di Aksi", fontSize = 12.sp, color = Color.Gray)

        Text(
            mainKomik.second,
            fontSize = 20.sp
        )

        Text(
            "ARCHE, LICO",
            fontSize = 12.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Murid ke-13 dari sekte Hwasan, Cheong Myeong, si pendekar sakti bunga plum akhirnya berhasil membunuh kepala sekte iblis chonma, namun...",
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { tab = "episode" },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Episode")
                if (tab == "episode") Divider(thickness = 2.dp)
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { tab = "serupa" },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Serial Serupa Lainnya")
                if (tab == "serupa") Divider(thickness = 2.dp)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (tab == "episode") {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("91 episode")
                Text("Terbaru", color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(8.dp))

            val episodeList = listOf(91, 90, 89, 88)

            LazyColumn {
                items(episodeList) { ep ->

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {

                        Text("Episode $ep", fontSize = 14.sp)

                        Text(
                            "2 hari lalu",
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    }

                    Divider()
                }
            }

        } else {

            LazyRow {
                items(serupaList) { (gambar, judul) ->

                    Column(modifier = Modifier.padding(end = 12.dp)) {

                        Image(
                            painter = painterResource(id = gambar),
                            contentDescription = null,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Text(judul, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Mungkin Kamu Suka")

            LazyRow {
                items(rekomendasiList) { (gambar, judul) ->

                    Column(modifier = Modifier.padding(end = 12.dp)) {

                        Image(
                            painter = painterResource(id = gambar),
                            contentDescription = null,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Text(judul, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}