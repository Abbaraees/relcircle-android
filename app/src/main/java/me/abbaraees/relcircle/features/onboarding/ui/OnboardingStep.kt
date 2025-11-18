package me.abbaraees.relcircle.features.onboarding.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class OnboardingStep(
    @StringRes val title: Int,
    @StringRes val description: Int,
    @DrawableRes val image: Int
)
