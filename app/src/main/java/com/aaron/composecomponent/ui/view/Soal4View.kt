package com.aaron.composecomponent.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aaron.composecomponent.R

@Composable
fun Soal4View() {
    // Variables

    // Sizes
    val sidePad = 16.dp

    // Colors
    val paleRed = 0xff816f6a
    val pink = 0xfff3dddc
    val transparentPaleRed = 0xff968883

    // Font
    val poppins = FontFamily(
        Font(R.font.poppins_regular, FontWeight.Normal),
        Font(R.font.poppins_bold, FontWeight.Bold),
        Font(R.font.poppins_light, FontWeight.Light),
        Font(R.font.poppins_semibold, FontWeight.SemiBold),
        Font(R.font.poppins_black, FontWeight.Black)
    )

    val headerStyle = TextStyle (
        fontFamily = poppins,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        color = Color.White
    )
    val header2Style = TextStyle (
        fontFamily = poppins,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        color = Color.White
    )
    val normalStyle = TextStyle (
        fontFamily = poppins,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        color = Color.White
    )




    // BACKGROUND
    Box (
        Modifier
            .fillMaxSize(),
    ) {
        // BG
        Image (
            painter = painterResource(R.drawable.sydney_opera_house_2),
            contentDescription = "Sydney Opera House",
            modifier = Modifier.fillMaxHeight(0.5f).fillMaxWidth(),
            contentScale = ContentScale.Crop,
        )

        // MODAL
        Box(
            modifier = Modifier.background(
                color = Color(paleRed),
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
            )
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .align(Alignment.BottomCenter)
        ) {

            // Layout for modal
            Column (
                modifier = Modifier.padding(
                    horizontal = sidePad,
                    vertical = 16.dp
                )
                    .fillMaxHeight()
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "My Travel Log",
                    textAlign = TextAlign.Center,
                    style = headerStyle,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                )

                Text(
                    text = "Sydney Opera House",
                    style = header2Style
                )

                // Location
                Row {
                    val locationColor = 0xff513037
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location",
                        tint = Color(locationColor)
                    )

                    Text(
                        text = "Sydney, Australia",
                        style = normalStyle
                    )
                }

                // Rating
                Row {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "StarFilled",
                        tint = Color(0xffddb55e)
                    )
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "StarFilled",
                        tint = Color(0xffddb55e)
                    )
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "StarFilled",
                        tint = Color(0xffddb55e)
                    )
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "StarFilled",
                        tint = Color(0xffddb55e)
                    )
                    // Unfilled
                    Icon(
                        imageVector = Icons.Default.StarBorder,
                        contentDescription = "StarUnfilled",
                        tint = Color.White
                    )

                    Spacer(
                        modifier = Modifier.width(4.dp)
                    )

                    Text(
                        text = "4.0",
                        style = normalStyle
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // SECTION 2 -> RATING FIELDS
                // Content
                var enjoyComment = remember { mutableStateOf("") }
                TextField(
                    value = enjoyComment.value,
                    onValueChange = { enjoyComment.value = it },
                    placeholder = {
                        Text(
                            text = "What did you enjoy most about your trip?",
                            style = normalStyle,
                            fontSize = 12.sp,
                            color = Color(pink)
                        )

                    },
                    singleLine = true,

                    // Styling
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.ThumbUp,
                            contentDescription = "Like",
                            tint = Color(pink)
                        )
                    },

                    shape = RoundedCornerShape(4.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(transparentPaleRed),
                        unfocusedContainerColor = Color(transparentPaleRed),
                        focusedIndicatorColor = Color(pink),
                        unfocusedIndicatorColor = Color(pink),
                        focusedTextColor = Color(pink),
                        unfocusedTextColor = Color(pink)
                    ),

                    modifier = Modifier.fillMaxWidth()
                )

                // favorite
                var favoriteComment = remember { mutableStateOf("") }
                TextField(
                    value = favoriteComment.value,
                    onValueChange = { favoriteComment.value = it },
                    placeholder = {
                        Text(
                            text = "What was your favorite spot?",
                            style = normalStyle,
                            fontSize = 12.sp,
                            color = Color(pink)
                        )

                    },
                    singleLine = true,

                    // Styling
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = "Like",
                            tint = Color(pink)
                        )
                    },

                    shape = RoundedCornerShape(4.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(transparentPaleRed),
                        unfocusedContainerColor = Color(transparentPaleRed),
                        focusedIndicatorColor = Color(pink),
                        unfocusedIndicatorColor = Color(pink),
                        focusedTextColor = Color(pink),
                        unfocusedTextColor = Color(pink)
                    ),

                    modifier = Modifier.fillMaxWidth()
                )

                // anything else
                var informationComment = remember { mutableStateOf("") }
                TextField(
                    value = informationComment.value,
                    onValueChange = { informationComment.value = it },
                    placeholder = {
                        Text(
                            text = "Anything else you'd like to add?",
                            style = normalStyle,
                            fontSize = 12.sp,
                            color = Color(pink)
                        )

                    },
                    singleLine = true,

                    // Styling
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = "Like",
                            tint = Color(pink)
                        )
                    },

                    shape = RoundedCornerShape(4.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(transparentPaleRed),
                        unfocusedContainerColor = Color(transparentPaleRed),
                        focusedIndicatorColor = Color(pink),
                        unfocusedIndicatorColor = Color(pink),
                        focusedTextColor = Color(pink),
                        unfocusedTextColor = Color(pink)
                    ),

                    modifier = Modifier.fillMaxWidth()
                )

                // BUTTONS
                Row (
                    modifier =
                        Modifier
                            .fillMaxHeight()
                            .fillMaxWidth()
                            .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Button Discard
                    Box(
                        modifier = Modifier.background(
                            color = Color.Red,
                            shape = RoundedCornerShape(8.dp)
                        )
                            .padding(vertical = 12.dp, horizontal = 24.dp)
                            .width(80.dp),

                        contentAlignment = Alignment.Center

                    ) {
                        Text(
                            text = "Discard",
                            style = normalStyle,
                            color = Color.White
                        )
                    }

                    // Button Save
                    Box(
                        modifier = Modifier.background(
                            color = Color(transparentPaleRed),
                            shape = RoundedCornerShape(8.dp)
                        )
                            .padding(vertical = 12.dp, horizontal = 24.dp)
                            .width(80.dp),

                        contentAlignment = Alignment.Center

                    ) {
                        Text(
                            text = "Save",
                            style = normalStyle,
                            color = Color.DarkGray
                        )
                    }
                }
            }
        }
    }
}









@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Soal4Preview() {
    Soal4View()
}