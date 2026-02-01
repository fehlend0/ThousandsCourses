package ru.vchernysheva.thousandscourses.feature.auth.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.vchernysheva.thousandscourses.feature.R
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.FilledButton
import ru.vchernysheva.thousandscourses.core.ui.reusable.textElements.Headline


@Composable
fun OnboardingView(viewModel: OnboardingViewModel, navigateToSignInView: () -> Unit) {
    val onboardingCompleted by viewModel.onboardingCompleted.collectAsState()

    LaunchedEffect(onboardingCompleted) {
        if (onboardingCompleted) {
            navigateToSignInView()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Spacer(modifier = Modifier.size(100.dp))

        Headline(text = stringResource(R.string.thousands_courses), textAlign = TextAlign.Center)

        Spacer(modifier = Modifier.size(32.dp))

        Image(
            painter = painterResource(R.drawable.courses),
            contentDescription = stringResource(R.string.courses_examples),
            modifier = Modifier
                .fillMaxWidth()
                .height(365.dp),
            contentScale = ContentScale.FillWidth
        )

        Spacer(modifier = Modifier.size(144.dp))

        FilledButton(
            onClick = { viewModel.onContinueButtonClicked() },
            text = stringResource(R.string.further),
            padding = PaddingValues(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.size(32.dp))
    }
}