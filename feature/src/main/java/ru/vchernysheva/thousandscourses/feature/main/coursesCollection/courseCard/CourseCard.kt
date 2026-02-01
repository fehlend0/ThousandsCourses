package ru.vchernysheva.thousandscourses.feature.main.coursesCollection.courseCard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import ru.vchernysheva.thousandscourses.feature.R
import ru.vchernysheva.thousandscourses.core.date.toLocalizedDate
import ru.vchernysheva.thousandscourses.data.courses.service.dto.Course
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.InlineButton
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.RoundIconButton
import ru.vchernysheva.thousandscourses.core.ui.reusable.textElements.InfoLabel

@Composable
fun CourseCard(
    course: Course,
    onBookmarkClick: () -> Unit
) { //  onDetailsButtonClicked: () -> Unit
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(238.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        HeaderImage(
            image = painterResource(R.drawable.cover),
            course = course,
            onBookmarkClick = onBookmarkClick
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = course.title,
                style = MaterialTheme.typography.titleMedium,
            )

            Spacer(modifier = Modifier.size(12.dp))

            Text(
                text = course.text,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.size(10.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "${course.price} ₽", style = MaterialTheme.typography.titleMedium)

                Spacer(modifier = Modifier.weight(1f))

                InlineButton(
                    onClick = {}, // onDetailsButtonClicked,
                    buttonText = stringResource(R.string.details),
                    iconPainter = painterResource(R.drawable.arrow_further),
                    iconContentDescription = stringResource(R.string.arrow_forward),
                    textStyle = MaterialTheme.typography.labelMedium,
                    horizontalArrangement = Arrangement.End
                )
            }
        }
    }
}

@Composable
fun HeaderImage(
    image: Painter,
    modifier: Modifier = Modifier,
    course: Course,
    onBookmarkClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(114.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
        ) {
            RoundIconButton(
                onClick = onBookmarkClick,
                painter = if (course.hasLike) painterResource(R.drawable.bookmark_fill) else painterResource(
                    R.drawable.bookmark
                ),
                contentDescription = stringResource(R.string.add_to_favourites),
                containerColor = MaterialTheme.colorScheme.scrim,
                contentColor = if (course.hasLike) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onPrimary,
                size = 28.dp,
                iconSize = 16.dp
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            InfoLabel(
                text = course.rate,
                leadingIcon = painterResource(R.drawable.star),
                leadingIconContentDescription = stringResource(R.string.rating)
            )

            InfoLabel(text = course.startDate.toLocalizedDate())
        }
    }
}
