package me.abbaraees.relcircle.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Row {
        Text(
            text = "Home",
            modifier = modifier
        )
        Button(onClick = {
            Toast.makeText(context, "Button Clicked", Toast.LENGTH_LONG).show()
        }) {
            Text(
                text = "Click Me",
            )
        }
    }
}