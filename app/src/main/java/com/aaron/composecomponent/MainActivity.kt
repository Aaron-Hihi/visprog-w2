package com.aaron.composecomponent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.aaron.composecomponent.ui.theme.ComposeComponentTheme
import com.aaron.composecomponent.ui.view.Soal1View
import com.aaron.composecomponent.ui.view.Soal2View
import com.aaron.composecomponent.ui.view.Soal3View
import com.aaron.composecomponent.ui.view.Soal4View

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeComponentTheme {
                Soal4View()
                //Scaffold(modifier = Modifier.fillMaxSize()) { //innerPadding ->
//                    Box(
//                        Modifier.padding(innerPadding)
//
//                    ) {
//                    }

                //}
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeComponentTheme {
        Greeting("Android")
    }
}