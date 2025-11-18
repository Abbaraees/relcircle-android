package me.abbaraees.relcircle.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import me.abbaraees.relcircle.features.auth.navigation.AuthDestination.Login
import me.abbaraees.relcircle.features.auth.navigation.authNavigation
import me.abbaraees.relcircle.features.auth.ui.screens.LoginScreen
import me.abbaraees.relcircle.features.circles.ui.screens.CirclesScreen
import me.abbaraees.relcircle.features.home.ui.HomeScreen
import me.abbaraees.relcircle.features.onboarding.ui.OnboardingScreen
import me.abbaraees.relcircle.features.profile.ui.ProfileScreen
import me.abbaraees.relcircle.features.reminders.ui.RemindersScreen
import me.abbaraees.relcircle.navigation.Destination.Circles
import me.abbaraees.relcircle.navigation.Destination.Home
import me.abbaraees.relcircle.navigation.Destination.Onboarding
import me.abbaraees.relcircle.navigation.Destination.Profile
import me.abbaraees.relcircle.navigation.Destination.Reminders

@Composable
fun RelCircleNavHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier
) {
    NavHost(navController, startDestination = startDestination) {
        composable<Home> {
            HomeScreen(modifier)
        }
        composable<Circles> {
            CirclesScreen(modifier)
        }
        authNavigation()
        composable<Onboarding> {
            OnboardingScreen {navController.navigate(Login) {
                popUpTo(Onboarding) {
                    inclusive = true
                }
            } }
        }
        composable<Reminders> {
            RemindersScreen()
        }
        composable<Profile> {
            ProfileScreen()
        }
        composable<Login> {
            LoginScreen()
        }


    }
}