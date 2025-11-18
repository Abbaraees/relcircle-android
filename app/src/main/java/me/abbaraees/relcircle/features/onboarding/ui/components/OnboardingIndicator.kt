package me.abbaraees.relcircle.features.onboarding.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun OnboardingIndicator(
    modifier: Modifier = Modifier,
    currentStep: Int = 0
) {
    val activeColor = MaterialTheme.colorScheme.primary
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        items(3) {
            Box(
                modifier = Modifier
                    .size(20.dp)
//                    .background(Color.LightGray)
                    .drawBehind {
                        drawCircle(color = if (it == currentStep )  activeColor else Color.LightGray, radius = 10.dp.toPx())
                    }
            ) { }
        }

    }
}

@Preview
@Composable
fun OnboardingIndicatorPreview() {
    MaterialTheme {
        OnboardingIndicator()
    }
}