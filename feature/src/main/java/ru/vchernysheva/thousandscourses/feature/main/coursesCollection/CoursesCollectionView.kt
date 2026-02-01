package ru.vchernysheva.thousandscourses.feature.main.coursesCollection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.vchernysheva.thousandscourses.feature.R
import ru.vchernysheva.thousandscourses.feature.main.coursesCollection.courseCard.CourseCard
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.InlineButton
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.RoundIconButton
import ru.vchernysheva.thousandscourses.core.ui.reusable.textElements.InputField

@Composable
fun CoursesCollectionView(
    viewModel: CoursesCollectionViewModel,
    // navigateToCourseDetailsView: (Int) -> Unit
) {
    val courses by viewModel.courses.collectAsState()
    val error by viewModel.error.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isSortOrderChanged by viewModel.isSortOrderChanged.collectAsState()

    val listState = rememberLazyListState()

    LaunchedEffect(isSortOrderChanged) {
        if (isSortOrderChanged) {
            listState.animateScrollToItem(0)
            viewModel.setIsSortOrderChanged()
        }
    }

    Column(modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 0.dp)) {
        Row(
            horizontalArrangement = Arrangement.Center
        ) {
            InputField(
                value = "",
                onValueChange = {},
                modifier = Modifier.weight(1f),
                placeholder = {
                    Placeholder()
                },
                enabled = false,
                containerColor = MaterialTheme.colorScheme.surface,
            )

            Spacer(modifier = Modifier.size(8.dp))

            RoundIconButton(
                onClick = {},
                painter = painterResource(R.drawable.funnel),
                contentDescription = stringResource(R.string.filter),
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            )
        }

        InlineButton(
            onClick = { viewModel.togglePublishDateSort() },
            buttonText = stringResource(R.string.by_add_date),
            iconPainter = painterResource(R.drawable.arrows),
            iconContentDescription = stringResource(R.string.by_add_date),
            horizontalArrangement = Arrangement.End,
            textStyle = MaterialTheme.typography.labelLarge
        )

        Spacer(modifier = Modifier.size(16.dp))

        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onBackground)
                }
            }

            error != null -> {
                Text(
                    text = error ?: "",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            courses.isEmpty() -> {
                Text(
                    text = stringResource(R.string.nothing_found),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }

            else -> {
                LazyColumn(
                    state = listState,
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
}

@Composable
fun Placeholder() {
    Row {
        Icon(
            painter = painterResource(R.drawable.search),
            contentDescription = stringResource(R.string.search),
            tint = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.size(16.dp))

        Text(text = stringResource(R.string.search_courses))
    }
}