package ru.vchernysheva.thousandscourses.feature.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.vchernysheva.thousandscourses.feature.R
import ru.vchernysheva.thousandscourses.core.ui.reusable.textElements.LargeTitle

@Composable
fun ProfileView(viewModel: ProfileViewModel) {
    Column(modifier = Modifier.padding(16.dp)) {
        LargeTitle(text = stringResource(R.string.account))
    }
}