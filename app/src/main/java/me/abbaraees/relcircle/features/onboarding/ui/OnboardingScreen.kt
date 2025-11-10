package me.abbaraees.relcircle.features.onboarding.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.abbaraees.relcircle.R
import me.abbaraees.relcircle.core.ui.theme.RelCircleTheme
import me.abbaraees.relcircle.features.onboarding.ui.components.OnboardingIndicator

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onNavigateToApp: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp)
    ) {
        // This inner column will now hold the content that should be centered vertically.
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f) // This makes the inner column take up available space, centering its content.
        ) {
            Image(
                painter = painterResource(R.drawable.onboarding1),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier
                    .fillMaxWidth(.9f)
                    .padding(vertical = 32.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Text(
                text = stringResource(R.string.onboarding1_title),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier
                    .padding(16.dp)
            )
            Text(
                text = stringResource(R.string.onboarding1_description),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        OnboardingIndicator(
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // This Button will be pushed to the bottom.
        Button(
            onClick = onNavigateToApp,
            modifier = Modifier
                .fillMaxWidth(1f)
        ) {
            Text("Next")
        }

    }
}


@Preview(showSystemUi = true)
@Composable
private fun OnboardingScreenPreview() {
    RelCircleTheme() {
        OnboardingScreen(onNavigateToApp = {})

    }
}