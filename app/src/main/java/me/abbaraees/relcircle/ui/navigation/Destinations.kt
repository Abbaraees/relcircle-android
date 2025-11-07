package me.abbaraees.relcircle.ui.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable


@Serializable
abstract class Destination

@Serializable
object Home: Destination()

@Serializable
object Circles: Destination()

data class NavbarDestination(
    val label: String,
    val icon: ImageVector,
    val destination: Destination,
    val onClick: () -> Unit
)