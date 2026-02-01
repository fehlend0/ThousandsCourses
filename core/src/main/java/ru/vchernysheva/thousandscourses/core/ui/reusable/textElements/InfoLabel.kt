package ru.vchernysheva.thousandscourses.core.ui.reusable.textElements

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun InfoLabel(
    text: String,
    modifier: Modifier = Modifier,
    leadingIcon: Painter? = null,
    leadingIconContentDescription: String? = null,
    horizontalPadding: Dp = 4.dp,
    verticalPadding: Dp = 6.dp,
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.scrim,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(
                horizontal = horizontalPadding,
                vertical = verticalPadding
            )
        ) {
            if (leadingIcon != null) {
                Icon(
                    painter = leadingIcon,
                    contentDescription = leadingIconContentDescription,
                    modifier = Modifier.size(10.dp, 10.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.width(4.dp))
            }

            Text(
                text = text,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1
            )
        }
    }
}
