package me.abbaraees.relcircle.features.onboarding.ui.viewmodel

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel

data class OnboardingState(
    val currentStep: Int = 0
)

data class OnboardingStep(
    val title: String,
    val description: String,
    val image: ImageVector
)


class OnboardingViewModel: ViewModel() {

}