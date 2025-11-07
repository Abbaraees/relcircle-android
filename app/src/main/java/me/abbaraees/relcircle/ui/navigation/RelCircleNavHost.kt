package me.abbaraees.relcircle.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import me.abbaraees.relcircle.ui.screens.CirclesScreen
import me.abbaraees.relcircle.ui.screens.HomeScreen

@Composable
fun RelCircleNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(navController, startDestination = Home) {
        composable<Home> {
            HomeScreen(modifier)
        }
        composable<Circles> {
            CirclesScreen(modifier)
        }

    }
}