package me.abbaraees.relcircle.features.auth.navigation

import kotlinx.serialization.Serializable



sealed class AuthDestination {
    @Serializable object AuthRoot: AuthDestination()
    @Serializable object Login: AuthDestination()
    @Serializable object Signup: AuthDestination()
}