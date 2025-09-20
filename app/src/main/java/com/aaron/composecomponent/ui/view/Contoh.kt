package com.aaron.composecomponent.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aaron.composecomponent.R

@Composable
fun Contoh(modifier: Modifier = Modifier) {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(
                id = R.drawable.oprec_cifair
            ),
            contentDescription = "Image",
            modifier = Modifier.padding(
                0.dp, 48.dp, 0.dp, 24.dp
            )
        )
        Text(
            text = "Don't forget to join us in Ciputra Fair 2026!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                24.dp, 0.dp, 24.dp, 24.dp
            )
        )

        Text(
            text = "Ciputra Fair is booth competition held by Universitas Ciputra's Student Council from the department of entrepreneurship. The purpose is to create entrepreneurs among high school students through bazaar competition, and finally can apply the values learned to their everyday lives.",
            fontSize = 12.sp,
            fontWeight = FontWeight.W300,
            modifier = Modifier.padding(
                24.dp, 0.dp, 24.dp, 24.dp
            )
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Contoh() {
    Contoh()
}