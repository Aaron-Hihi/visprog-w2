package com.aaron.composecomponent.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aaron.composecomponent.R
import com.aaron.composecomponent.ui.theme.Spacing

@Composable
fun Soal2View() {
    // Variables
    val sidePad = 16.dp
    val darkYellow = 0xffd1a55a
    val headerStyle = TextStyle (
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp,
        fontSize = 16.sp
    )
    val lightGreyColor = 0xffeeeeee
    val greyColor = 0xffbbbbbb
    val darkGreyColor = 0xff444444
    val greyStyle = TextStyle (
        fontWeight = FontWeight.Light,
        letterSpacing = 1.sp,
        fontSize = 16.sp,
        color = Color(darkGreyColor)
    )



    // BACKGROUND
    Box (
        Modifier
            .background(color = Color(darkYellow))
            .fillMaxWidth()
            .fillMaxHeight()
    ) {

        // LAYOUT
        Column(
            Modifier
                .padding(top = Spacing.lg)
                .fillMaxWidth()
        ) {

            // SECTION 1 - HEADER
            Row (
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = sidePad),
                verticalAlignment = Alignment.CenterVertically,
            ) {

                // Weight offset
                Box (
                    modifier = Modifier.weight(weight = 1f)
                ) {

                    // Box background
                    Box (
                        Modifier.background(
                            color = Color(0x33FFFFFF),
                            shape = RoundedCornerShape(16.dp)
                        )
                    ) {

                        // Back button layout
                        Row (
                            Modifier.padding(12.dp, 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            // Back text
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Go back",
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )

                            Text(
                                text = "Go back",
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                Text (
                    text = "My Basket",
                    textAlign = TextAlign.Center,
                    style = headerStyle,
                    color = Color.White,
                    modifier = Modifier.weight(weight = 1f)
                )

                Spacer (
                    Modifier.weight(weight = 1f)
                )
            }

            Spacer (
                Modifier.height(Spacing.md)
            )


            // SECTION 2 -> MENU
            // Menu Background
            Box (
                modifier = Modifier.background(
                    color = Color(greyColor)
                )
                    .fillMaxWidth()
                    .height(80.dp)
            ) {

                // Per row
                Row (
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .padding(vertical = Spacing.md, horizontal = sidePad)
                        .fillMaxHeight()
                        .fillMaxWidth()
                ) {

                    Row (
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        // Image
                        Image (
                            painter = painterResource(R.drawable.quinoa_fruit_salad),
                            contentDescription = "Quinoa fruit salad",
                            modifier = Modifier
                                .size(48.dp),
                            contentScale = ContentScale.Crop
                        )

                        Column (
                            verticalArrangement = Arrangement.SpaceEvenly,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            Text (
                                text = "Quinoa fruit salad",
                                style = headerStyle
                            )

                            Text (
                                text = "2 x Rp 100.000",
                                style = greyStyle,
                                color = Color(darkGreyColor),
                                fontSize = 12.sp
                            )

                        }
                    }

                    Text (
                        text = "Rp 200.000",
                        style = headerStyle
                    )
                }
            }


            // SECTION 3 -> CARD HOLDER

            Box (
                modifier = Modifier.background(
                    color = Color.White
                )
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {

                // Layout for "modal"
                Column (
                    modifier = Modifier.padding(
                        horizontal = sidePad,
                        vertical = 16.dp
                    )
                        .fillMaxHeight()
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color(greyColor),
                        )
                    }

                    // Card Holder Name
                    Column (
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Column (
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Card Holders Name",
                                style = headerStyle
                            )

                            var cardHolderName = remember { mutableStateOf("") }

                            TextField(
                                value = cardHolderName.value,
                                onValueChange = { cardHolderName.value = it },
                                placeholder = {
                                    Text(
                                        text = "Input your name here",
                                        style = greyStyle,
                                        color = Color(darkGreyColor)
                                    )

                                },
                                singleLine = true,

                                // Styling
                                shape = RoundedCornerShape(16.dp),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color(lightGreyColor),
                                    unfocusedContainerColor = Color(lightGreyColor),
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                ),

                                modifier = Modifier.fillMaxWidth()
                                    .border(
                                        width = 1.dp,
                                        color = Color(greyColor),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                            )
                        }


                        // Card Number
                        Column (
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Card Number",
                                style = headerStyle
                            )

                            var cardNumber = remember { mutableStateOf("") }

                            TextField(
                                value = cardNumber.value,
                                onValueChange = { cardNumber.value = it },
                                placeholder = {
                                    Text(
                                        text = "Input your number here",
                                        style = greyStyle,
                                        color = Color(darkGreyColor)
                                    )

                                },
                                singleLine = true,

                                // Styling
                                shape = RoundedCornerShape(16.dp),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color(lightGreyColor),
                                    unfocusedContainerColor = Color(lightGreyColor),
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                ),

                                modifier = Modifier.fillMaxWidth()
                                    .border(
                                        width = 1.dp,
                                        color = Color(greyColor),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                            )
                        }


                        // Date & CCV
                        Row (
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {

                            // Date
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)

                            ) {
                                Text(
                                    text = "Date",
                                    style = headerStyle
                                )

                                var date = remember { mutableStateOf("") }

                                TextField(
                                    value = date.value,
                                    onValueChange = { date.value = it },
                                    placeholder = {
                                        Text(
                                            text = "10/30",
                                            style = greyStyle,
                                            color = Color(darkGreyColor)
                                        )

                                    },
                                    singleLine = true,

                                    // Styling
                                    shape = RoundedCornerShape(16.dp),
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = Color(lightGreyColor),
                                        unfocusedContainerColor = Color(lightGreyColor),
                                        focusedIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent,
                                    ),

                                    modifier = Modifier.fillMaxWidth()
                                        .border(
                                            width = 1.dp,
                                            color = Color(greyColor),
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                )
                            }

                            // CCV
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "CCV",
                                    style = headerStyle
                                )

                                var date = remember { mutableStateOf("") }

                                TextField(
                                    value = date.value,
                                    onValueChange = { date.value = it },
                                    placeholder = {
                                        Text(
                                            text = "123",
                                            style = greyStyle,
                                            color = Color(darkGreyColor)
                                        )

                                    },
                                    singleLine = true,

                                    // Styling
                                    shape = RoundedCornerShape(16.dp),
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = Color(lightGreyColor),
                                        unfocusedContainerColor = Color(lightGreyColor),
                                        focusedIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent,
                                    ),

                                    modifier = Modifier.fillMaxWidth()
                                        .border(
                                            width = 1.dp,
                                            color = Color(greyColor),
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                )
                            }
                        }

                        Spacer(
                            Modifier.height(Spacing.xs)
                        )

                        // Button
                        Box (
                            modifier = Modifier.height(48.dp)
                                .fillMaxWidth()
                                .background(
                                    color = Color(darkYellow),
                                    shape = RoundedCornerShape(16.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text (
                                text = "Complete Order",
                                style = headerStyle,
                                color = Color.White
                            )
                        }
                    }

                    Spacer (
                        Modifier.height(4.dp)
                    )
                }
            }
        }
    }
}






@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Soal2Preview() {
    Soal2View()
}

