package me.abbaraees.relcircle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import me.abbaraees.relcircle.core.ui.screens.RelCircleScreen
import me.abbaraees.relcircle.core.ui.theme.RelCircleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            RelCircleTheme {
                RelCircleScreen(navController)
            }
        }
    }
}