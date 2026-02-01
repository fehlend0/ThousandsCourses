package ru.vchernysheva.thousandscourses.core.ui.reusable.buttons

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp

@Composable
fun InlineButton(
    onClick: () -> Unit,
    text: String = "",
    buttonText: String,
    iconPainter: Painter? = null,
    iconContentDescription: String? = null,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Center,
    textStyle: TextStyle = MaterialTheme.typography.labelMedium
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (text.isNotEmpty()) {
            Text(
                text = text,
                style = textStyle
            )
            Spacer(modifier = Modifier.size(5.dp))
        }

        Row(
            modifier = Modifier.clickable(onClick = onClick),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = buttonText,
                style = textStyle,
                color = MaterialTheme.colorScheme.primary
            )

            if (iconPainter != null && iconContentDescription != null) {
                Spacer(modifier = Modifier.size(4.dp))
                Icon(
                    painter = iconPainter,
                    contentDescription = iconContentDescription,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}