package me.abbaraees.relcircle.core.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import me.abbaraees.relcircle.features.auth.navigation.AuthDestination.Login
import me.abbaraees.relcircle.features.auth.navigation.AuthDestination.Signup
import me.abbaraees.relcircle.navigation.Destination.Onboarding
import me.abbaraees.relcircle.navigation.RelCircleNavBar
import me.abbaraees.relcircle.navigation.RelCircleNavHost

@Composable
fun RelCircleScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val preAuthDestinations = listOf(
        Onboarding::class.qualifiedName,
        Login::class.qualifiedName,
        Signup::class.qualifiedName
    )

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val showNavbar = currentDestination?.route !in preAuthDestinations

    Scaffold(
        bottomBar = {
            if (showNavbar) {
                RelCircleNavBar(navController)
            }
        }
    ) { innerPadding ->
        RelCircleNavHost(
            navController,
            startDestination = Onboarding,
            modifier
                .padding(innerPadding)
        )
    }
}