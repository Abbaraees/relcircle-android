package me.abbaraees.relcircle.features.onboarding.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import me.abbaraees.relcircle.R
import me.abbaraees.relcircle.core.ui.theme.RelCircleTheme
import me.abbaraees.relcircle.features.onboarding.ui.components.OnboardingIndicator

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onNavigateToApp: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = {3})
    val coroutineScope = rememberCoroutineScope()
    val buttonText = if (pagerState.currentPage == 2) "Get Started" else "Next"
    val onboardingSteps = listOf(
        OnboardingStep(
            title = R.string.onboarding1_title,
            description = R.string.onboarding1_description,
            image = R.drawable.onboarding1
        ),
        OnboardingStep(
            title = R.string.onboarding2_title,
            description = R.string.onboarding2_description,
            image = R.drawable.onboarding2
        ),
        OnboardingStep(
            title = R.string.onboarding3_title,
            description = R.string.onboarding3_description,
            image = R.drawable.onboarding3
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(bottom = 32.dp),
            modifier = Modifier
                .fillMaxHeight(.95f)
        ) { page ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .fillMaxSize()
            ) {
                // This inner column will now hold the content that should be centered vertically.
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.weight(1f) // This makes the inner column take up available space, centering its content.
                ) {

                    Image(
                        painter = painterResource(onboardingSteps[page].image),
                        contentDescription = null,
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier
                            .fillMaxWidth(.9f)
                            .padding(vertical = 32.dp)
                            .clip(RoundedCornerShape(10.dp))
                    )
                    Text(
                        text = stringResource(onboardingSteps[page].title),
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier
                            .padding(16.dp)
                    )
                    Text(
                        text = stringResource(onboardingSteps[page].description),
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                OnboardingIndicator(
                    currentStep = page,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                // This Button will be pushed to the bottom.


            }
        }

        Button(
            onClick = {
                if (pagerState.currentPage == 2) onNavigateToApp()
                else
                    coroutineScope.launch { pagerState.scrollToPage(pagerState.currentPage + 1) }
            },
            modifier = Modifier
                .fillMaxWidth(1f)
        ) {
            Text(text = buttonText)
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