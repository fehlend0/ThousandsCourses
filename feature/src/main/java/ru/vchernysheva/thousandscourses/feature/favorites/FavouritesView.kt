package ru.vchernysheva.thousandscourses.feature.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.vchernysheva.thousandscourses.feature.R
import ru.vchernysheva.thousandscourses.feature.main.coursesCollection.courseCard.CourseCard
import ru.vchernysheva.thousandscourses.core.ui.reusable.textElements.LargeTitle

@Composable
fun FavouritesView(viewModel: FavouritesViewModel) {
    val courses by viewModel.courses.collectAsState()

    Column(modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 0.dp)) {
        LargeTitle(text = stringResource(R.string.favourite_courses))

        if (courses.isEmpty()) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text(
                    text = stringResource(R.string.nothing_found),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(
                    items = courses,
                    key = { it.id }
                ) { course ->
                    CourseCard(
                        course = course,
                        onBookmarkClick = { viewModel.onBookmarkClick(course.id) }
                    )
                }
            }
        }
    }
}