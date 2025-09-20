package com.aaron.composecomponent.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aaron.composecomponent.ui.theme.Spacing
import com.aaron.composecomponent.R

@Composable
fun Soal1View() {
    val darkYellowText = 0xFFD3A75B
    val greyText = 0xFFAAAAAAA

    val h2TextStyle = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.W500
    )

    // BACKGROUND
    Box (
        Modifier
            .background(color = Color(0xFFF6F6F6))
            .fillMaxWidth()
            .fillMaxHeight()
    ) {

        // LAYOUT
        Column(
            Modifier
                .padding(top = Spacing.lg)
                .safeContentPadding()
                .fillMaxWidth()
        ) {

            // FIRST ROW - TOP BAR
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // MENU
                Icon (
                    imageVector = Icons.Filled.Menu,
                    contentDescription = "Menu",
                )

                // BASKET
                Box (
                    Modifier
                        .background(
                            color = Color(0xFFFBF0DE),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .height(32.dp)

                        .padding(
                            horizontal = 14.dp
                        )
                ) {

                    Row (
                        modifier = Modifier.fillMaxHeight(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon (
                            imageVector = Icons.Filled.ShoppingCart,
                            contentDescription = "Shopping cart",
                            tint = Color(0xFFD3A75B)
                        )

                        Spacer (Modifier.width(Spacing.xs))

                        Text (
                            text = "My Basket",
                            color = Color(darkYellowText),
                            fontWeight = FontWeight.W500
                        )
                    }
                }
            }

            Spacer (
                modifier = Modifier.height(Spacing.sm)
            )

            // GREETINGS
            Text (
                text = "Hello Aaron,",
                fontWeight = FontWeight.W300,
                fontSize = 24.sp,
                modifier = Modifier.padding(bottom = Spacing.sm)
            )

            Text (
                text = "What fruit salad combo do you want today?",
                fontWeight = FontWeight.W700,
                fontSize = 24.sp
            )

            Spacer (
                Modifier.height(Spacing.lg)
            )

            // SEARCH BAR
            var searchText = remember  {mutableStateOf("")}

            TextField (
                value = searchText.value,
                onValueChange = { searchText.value = it },
                placeholder = {
                    Text(text = "Search for fruit salad combos",
                        color = Color(greyText),
                        fontSize = 14.sp,
                        letterSpacing = 0.sp
                        )

                              },
                singleLine = true,

                // Styling
                leadingIcon = {
                    Icon(imageVector = Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = Color(greyText))
                              },
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),

                modifier = Modifier.fillMaxWidth()
            )

//            Box (
//                Modifier
//                    .background(
//                        color = Color.White,
//                        shape = RoundedCornerShape(16.dp)
//                    )
//                    .height(48.dp)
//                    .fillMaxWidth()
//            ) {
//                Row (
//                    Modifier.fillMaxHeight(),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Spacer (
//                        Modifier.width(Spacing.sm)
//                    )
//
//                    Icon (
//                        imageVector = Icons.Filled.Search,
//                        contentDescription = "Search"
//                    )
//
//                    Spacer (
//                        Modifier.width(Spacing.sm)
//                    )
//
//                    Text (
//                        text = "Search for fruit salad combos",
//                        color = Color(greyText)
//                    )
//                }
//            }

            Spacer (
                Modifier.height(Spacing.lg)
            )

            // RECOMMENDED COMBO SCROLL
            Text (
                text = "Recommended Combo",
                style = h2TextStyle
            )

            Spacer (
                Modifier.height(Spacing.md)
            )

            Row (
                Modifier.horizontalScroll(
                    state = rememberScrollState()
                ),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // CARDS (Recommended Combos)
                val cardBgModifier = Modifier
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .height(190.dp)
                    .width(128.dp)
                    .clip(RoundedCornerShape(16.dp))

                Box (cardBgModifier) {
                    Column {
                        // IMAGE and FAV
                        Box (
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.TopEnd,
                        ) {
                            Image (
                                painter = painterResource(R.drawable.honey_lime),
                                contentDescription = "Honey lime combo",
                                modifier = Modifier
                                    .height(100.dp)
                                    .fillMaxSize(),
                                contentScale = ContentScale.Crop

                            )

                            Icon (
                                imageVector = Icons.Filled.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = Color(darkYellowText),
                                modifier = Modifier.padding(Spacing.sm)
                            )
                        }

                        // CARD TEXT
                        Column (
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text (
                                text = "Honey lime combo",
                                fontWeight = FontWeight.Bold
                            )

                            // CARD BOTTOM NAV
                            Row (
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Text(
                                    text = "Rp 70.000",
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(darkYellowText),

                                )

                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "Add",
                                    tint = Color(darkYellowText),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }



                    }
                }

                Box (cardBgModifier) {
                    Column {
                        // IMAGE and FAV
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.TopEnd,
                        ) {
                            Image(
                                painter = painterResource(R.drawable.berry_mango),
                                contentDescription = "Berry mango combo",
                                modifier = Modifier
                                    .height(100.dp)
                                    .fillMaxSize(),
                                contentScale = ContentScale.Crop

                            )

                            Icon(
                                imageVector = Icons.Filled.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = Color(darkYellowText),
                                modifier = Modifier.padding(Spacing.sm)
                            )
                        }

                        // CARD TEXT
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Berry mango combo",
                                fontWeight = FontWeight.Bold
                            )

                            // CARD BOTTOM NAV
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Text(
                                    text = "Rp 80.000",
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(darkYellowText),

                                    )

                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "Add",
                                    tint = Color(darkYellowText),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(
                Modifier.height(Spacing.lg)
            )

            // OTHER SCROLL
            Row (
                horizontalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                Box {
                    Text(
                        text = "Hottest",
                        style = h2TextStyle,
                        modifier = Modifier.drawBehind() {
                            drawLine(
                                color = Color(darkYellowText),
                                start = Offset(x = 0f, y = size.height + 2.dp.toPx()),
                                end = Offset(x = 30.dp.toPx(), y = size.height + 2.dp.toPx()),
                                strokeWidth = 2.dp.toPx()
                            )
                        }

                    )
                }

                Text(
                    text = "Popular",
                    style = h2TextStyle,
                    color = Color(greyText)
                )

                Text(
                    text = "New Combo",
                    style = h2TextStyle,
                    color = Color(greyText)
                )

                Text(
                    text = "Top",
                    style = h2TextStyle,
                    color = Color(greyText)
                )
            }
            
            Spacer (
                Modifier.height(Spacing.md)
            )

            // CARDS (Hottest)
            Row (
                Modifier.horizontalScroll(
                    state = rememberScrollState(),
                    enabled = true
                ),

                horizontalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                val cardBgModifier = Modifier
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .height(150.dp)
                    .width(128.dp)
                    .clip(RoundedCornerShape(16.dp))

                Box(modifier = cardBgModifier.background(Color(0xFFfdfae8))) {
                    Column {
                        // IMAGE and FAV
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.TopEnd,
                        ) {
                            Image(
                                painter = painterResource(R.drawable.quinoa_fruit_salad),
                                contentDescription = "Quinoa fruit salad",
                                modifier = Modifier
                                    .height(80.dp)
                                    .fillMaxSize(),
                                contentScale = ContentScale.Crop

                            )

                            Icon(
                                imageVector = Icons.Filled.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = Color(darkYellowText),
                                modifier = Modifier.padding(Spacing.sm)
                            )
                        }

                        // CARD TEXT
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Quinoa fruit salad",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )

                            // CARD BOTTOM NAV
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Text(
                                    text = "Rp 100.000",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(darkYellowText),
                                )

                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "Add",
                                    tint = Color(darkYellowText),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
                Box(cardBgModifier.background(Color(0xFFf7f1f5))) {
                    Column {
                        // IMAGE and FAV
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.TopEnd,
                        ) {
                            Image(
                                painter = painterResource(R.drawable.tropical_food_salad),
                                contentDescription = "Tropical fruit salad",
                                modifier = Modifier
                                    .height(80.dp)
                                    .fillMaxSize(),
                                contentScale = ContentScale.Crop

                            )

                            Icon(
                                imageVector = Icons.Filled.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = Color(darkYellowText),
                                modifier = Modifier.padding(Spacing.sm)
                            )
                        }

                        // CARD TEXT
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Tropical fruit salad",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )

                            // CARD BOTTOM NAV
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Text(
                                    text = "Rp 97.000",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(darkYellowText),
                                )

                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "Add",
                                    tint = Color(darkYellowText),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                Box(cardBgModifier.background(Color(0xFFf1f5fe))) {
                    Column {
                        // IMAGE and FAV
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.TopEnd,
                        ) {
                            Image(
                                painter = painterResource(R.drawable.melon_fruit_salad),
                                contentDescription = "Melon fruit salad",
                                modifier = Modifier
                                    .height(80.dp)
                                    .fillMaxSize(),
                                contentScale = ContentScale.Crop

                            )

                            Icon(
                                imageVector = Icons.Filled.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = Color(darkYellowText),
                                modifier = Modifier.padding(Spacing.sm)
                            )
                        }

                        // CARD TEXT
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Melon fruit salad",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )

                            // CARD BOTTOM NAV
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Text(
                                    text = "Rp 120.000",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(darkYellowText),
                                )

                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "Add",
                                    tint = Color(darkYellowText),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Soal1Preview() {
    Soal1View()
//    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//        Box(
//            Modifier.padding(innerPadding)
//
//        ) {
//
//        }
//    }
}