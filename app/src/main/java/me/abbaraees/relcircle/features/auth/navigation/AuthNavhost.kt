package me.abbaraees.relcircle.features.auth.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import me.abbaraees.relcircle.features.auth.navigation.AuthDestination.AuthRoot
import me.abbaraees.relcircle.features.auth.navigation.AuthDestination.Login
import me.abbaraees.relcircle.features.auth.ui.screens.LoginScreen

fun NavGraphBuilder.authNavigation() {
    navigation<AuthRoot>(Login) {
        composable<Login>() {
            LoginScreen()
        }
    }
}