package mohamed.mgd.expandablecard.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import mohamed.mgd.expandablecard.R
import mohamed.mgd.expandablecard.ui.theme.ExpandableCardTheme
import mohamed.mgd.expandablecard.ui.theme.Shapes

/**
 * An expandable card composable that displays a title header with an animated arrow button
 * that smoothly expands and collapses detailed text content underneath.
 *
 * @param modifier The modifier to be applied to the Card.
 * @param title Header title text.
 * @param desc Detailed description text displayed when expanded.
 */
@Composable
fun ExpandableCard(
    modifier: Modifier = Modifier,
    title: String = "Title",
    titleFontSize: TextUnit = MaterialTheme.typography.titleLarge.fontSize,
    titleFontWeight: FontWeight = FontWeight.Bold,
    desc: String = "desc",
    descFontSize: TextUnit = MaterialTheme.typography.bodyMedium.fontSize,
    descFontWeight: FontWeight = FontWeight.Normal,
    cardColor: CardColors = CardDefaults.cardColors(),
    padding: Dp = 12.dp
) {
    var expandState by remember { mutableStateOf(false) }
    val rotationState by animateFloatAsState(
        targetValue = if (expandState) 180f else 0f,
        label = "rotation"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = tween(
                    durationMillis = 300,
                    easing = FastOutSlowInEasing
                )
            ),
        shape = Shapes.large,
        colors = cardColor

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .safeDrawingPadding()
                    .padding(bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Add weight so long titles won't push icon outside frame
                Text(
                    title,
                    fontSize = titleFontSize,
                    fontWeight = titleFontWeight,
                    modifier = Modifier.weight(1f),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                IconButton(
                    modifier = Modifier
                        .alpha(.6f)
                        .rotate(rotationState),
                    colors = IconButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.inversePrimary,
                        disabledContentColor = MaterialTheme.colorScheme.secondary,
                        disabledContainerColor = MaterialTheme.colorScheme.secondaryFixed,
                    ),
                    onClick = {
                        expandState = !expandState
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = stringResource(R.string.expand_icon),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            AnimatedVisibility(
                visible = expandState,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Text(
                    desc,
                    fontSize = descFontSize,
                    fontWeight = descFontWeight
                )
            }

        }

    }

}

@Preview(showBackground = true)
@Composable
private fun ExpandableCardPreview() {
    ExpandableCardTheme {
        ExpandableCard(
            title = stringResource(R.string.what_is_jetpack_compose),
            desc = stringResource(R.string.jetpack_compose_desc),
            modifier = Modifier.padding(16.dp)
        )
    }
}
