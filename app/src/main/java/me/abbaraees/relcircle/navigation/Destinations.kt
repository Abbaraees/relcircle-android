package me.abbaraees.relcircle.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable
import me.abbaraees.relcircle.navigation.Destination.Circles
import me.abbaraees.relcircle.navigation.Destination.Home
import me.abbaraees.relcircle.navigation.Destination.Profile
import me.abbaraees.relcircle.navigation.Destination.Reminders


sealed class Destination {
    @Serializable object Home : Destination()
    @Serializable object Circles : Destination()
    @Serializable object Onboarding : Destination()
    @Serializable object Reminders : Destination()
    @Serializable object Profile : Destination()
}

data class NavbarDestination(
    val label: String,
    val icon: ImageVector,
    val destination: Destination,
)

val navbarDestinations: List<NavbarDestination> = listOf(
    NavbarDestination(
        label = "Home",
        icon = Icons.Default.Home,
        destination = Home,
    ),
    NavbarDestination(
        label = "Circles",
        icon = Icons.Default.Menu,
        destination = Circles,
    ),
    NavbarDestination(
        label = "Reminders",
        icon = Icons.Default.Notifications,
        destination = Reminders,
    ),
    NavbarDestination(
        label = "Profile",
        icon = Icons.Default.AccountCircle,
        destination = Profile,
    )
)