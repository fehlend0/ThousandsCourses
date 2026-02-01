package ru.vchernysheva.thousandscourses.feature.main.bottomBar

import ru.vchernysheva.thousandscourses.feature.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import ru.vchernysheva.thousandscourses.core.navigation.Routes
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.IconButton

@Composable
fun BottomBar(navController: NavController) {
    val backStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = backStackEntry?.destination?.route

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outline)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(color = MaterialTheme.colorScheme.surface)
        ) {
            IconButton(
                onClick = { navController.navigate(Routes.COURSES_COLLECTION) },
                iconRes = R.drawable.house,
                text = stringResource(R.string.main),
                contentDescription = stringResource(R.string.main),
                isToggled = currentRoute == Routes.COURSES_COLLECTION || currentRoute == Routes.COURSE_DETAILS,
                modifier = Modifier.weight(1f),
            )

            IconButton(
                onClick = { navController.navigate(Routes.FAVOURITES) },
                iconRes = R.drawable.bookmark,
                text = stringResource(R.string.favourites),
                contentDescription = stringResource(R.string.favourites),
                isToggled = currentRoute == Routes.FAVOURITES,
                modifier = Modifier.weight(1f),
            )

            IconButton(
                onClick = { navController.navigate(Routes.PROFILE) },
                iconRes = R.drawable.person,
                text = stringResource(R.string.profile),
                contentDescription = stringResource(R.string.profile),
                isToggled = currentRoute == Routes.PROFILE,
                modifier = Modifier.weight(1f),
            )
        }
    }

}