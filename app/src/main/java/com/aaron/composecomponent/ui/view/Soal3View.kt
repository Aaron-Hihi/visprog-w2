package com.aaron.composecomponent.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aaron.composecomponent.R
import com.aaron.composecomponent.ui.theme.Spacing

@Composable
fun Soal3View() {
    // Variables
    val sidePad = 16.dp
    val darkGreen = 0xff415e55
    val lightGreyColor = 0xff999999
    val darkGreyColor = 0xff444444
    val navyColor = 0xff203757
    val headerStyle = TextStyle (
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp
    )
    val navBarStyle = TextStyle (
        fontSize = 16.sp,
        letterSpacing = 1.sp
    )




    // BACKGROUND
    Box (
        Modifier
            .background(color = Color(darkGreen))
            .fillMaxWidth()
            .fillMaxHeight(),
        contentAlignment = Alignment.BottomCenter
    ) {

        // LAYOUT W/O NAVBAR
        Column(
            Modifier
                .padding(top = Spacing.lg)
                .fillMaxWidth()
                .fillMaxHeight()
        ) {

            // SECTION 1 - HEADER
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // Header text
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = sidePad),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Beranda",
                        textAlign = TextAlign.Center,
                        style = headerStyle,
                        color = Color.White
                    )

                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notification",
                        tint = Color.White,
                    )
                }

                // Banner
                Box(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = sidePad)
                        .aspectRatio(16 / 9f),
                    contentAlignment = Alignment.Center
                ) {

                    // Photo
                    Image(
                        painter = painterResource(R.drawable.welcome_banner),
                        contentDescription = "Welcome banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(16.dp))
                    )
                }

                // Two dots
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier.background(
                            color = Color.White,
                            shape = CircleShape
                        )
                            .size(8.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(8.dp)
                    )

                    Box(
                        modifier = Modifier.background(
                            color = Color(0xffbbbbbb),
                            shape = CircleShape
                        )
                            .size(8.dp)
                    )
                }
            }



            Spacer(
                Modifier.height(Spacing.md)
            )


            // SECTION 2 -> "MODAL"

            // Background
            Box(
                modifier = Modifier.background(
                    color = Color.White,
                    shape = RoundedCornerShape(16.dp)
                )
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {

                // Layout for "modal"
                Column(
                    modifier = Modifier.padding(
                        horizontal = sidePad,
                        vertical = 16.dp
                    )
                        .fillMaxHeight()
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    // Line for modal
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier.background(
                                color = Color(0xffbbbbbb),
                                shape = RoundedCornerShape(16.dp)
                            )
                                .height(6.dp)
                                .width(84.dp)
                        )
                    }

                    // Content
                    Text(
                        text = "Pengajuan Permohonan dan Status",
                        style = headerStyle,
                        color = Color(navyColor)
                    )


                    // Pengajuan Permohonan BUTTON
                    Box(
                        modifier = Modifier.background(
                            color = Color(navyColor),
                            shape = RoundedCornerShape(16.dp)
                        )
                            .height(48.dp)
                    ) {

                        // Pengajuan Permohonan Content
                        Row(
                            modifier =
                                Modifier
                                    .fillMaxHeight()
                                    .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Pengajuan Permohonan",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(
                                Modifier.width(12.dp)
                            )

                            Icon(
                                imageVector = Icons.Filled.AddCircle,
                                contentDescription = "Add pengajuan permohonan",
                                tint = Color.White
                            )
                        }
                    }

                    // Data diri
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color(darkGreen),
                                shape = RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            // Data diri HEADER (with next icon)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "AARON HANS ADIPUTRA",
                                    fontSize = 20.sp,
                                    color = Color.White
                                )

                                Icon(
                                    modifier = Modifier.size(16.dp),
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                                    contentDescription = "Next",
                                    tint = Color.White
                                )
                            }

                            // Data diri per row (pemohon)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Jumlah Pemohon",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )

                                Text(
                                    text = ": ",
                                    fontSize = 16.sp,
                                    color = Color.White,
                                )

                                Text(
                                    text = "1 orang",
                                    fontSize = 16.sp,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )
                            }

                            // Data diri per row (Tanggal kedatangan)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Tanggal Kedatangan",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )

                                Text(
                                    text = ": ",
                                    fontSize = 16.sp,
                                    color = Color.White,
                                )

                                Text(
                                    text = "Selasa, 2 September 2025",
                                    fontSize = 16.sp,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )
                            }


                            // Data diri per row (Jam kedatangan)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Jam Kedatangan",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )

                                Text(
                                    text = ": ",
                                    fontSize = 16.sp,
                                    color = Color.White,
                                )

                                Text(
                                    text = "(10:01-11:00)",
                                    fontSize = 16.sp,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )
                            }

                            // Line
                            HorizontalDivider(
                                color = Color(lightGreyColor)
                            )


                            // Data diri per row (Status)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Status",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )

                                Text(
                                    text = ": ",
                                    fontSize = 16.sp,
                                    color = Color.White,
                                )

                                Text(
                                    text = "SUDAH TERBAYAR",
                                    fontSize = 16.sp,
                                    color = Color.White,

                                    modifier = Modifier.weight(1f)
                                )
                            }

                        }
                    }
                }

                Spacer(
                    Modifier.height(4.dp)
                )
            }
        }

        // SECTION 3 -> "NAVBAR"
        // Background
        Box(
            modifier = Modifier.background(
                color = Color(navyColor),
                shape = RoundedCornerShape(16.dp, 16.dp, 0.dp, 0.dp)
            )
                .fillMaxWidth()
                .height(80.dp)
        ) {
            // Contents
            Row(
                modifier = Modifier
                    .padding(top = 12.dp, bottom = 20.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {

                // Option 1
                Column(
                    modifier = Modifier
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "Beranda",
                        tint = Color.White
                    )

                    Text(
                        text = "Beranda",
                        color = Color.White
                    )
                }

                // Option 2
                Column(
                    modifier = Modifier
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        imageVector = Icons.Default.Book,
                        contentDescription = "Riwayat",
                        tint = Color(lightGreyColor)
                    )

                    Text(
                        text = "Riwayat",
                        color = Color(lightGreyColor)
                    )
                }

                // Option 2
                Column(
                    modifier = Modifier
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Informasi",
                        tint = Color(lightGreyColor)
                    )

                    Text(
                        text = "Informasi",
                        color = Color(lightGreyColor)
                    )
                }

                // Option 4
                Column(
                    modifier = Modifier
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Profile",
                        tint = Color(lightGreyColor)
                    )

                    Text(
                        text = "Profile",
                        color = Color(lightGreyColor)
                    )
                }
            }
        }
    }
}









@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Soal3Preview() {
    Soal3View()
}