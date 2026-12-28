package cz.utb.receptbox.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cz.utb.receptbox.model.Meal
import cz.utb.receptbox.model.sampleMeals
import cz.utb.receptbox.ui.theme.PhotoSand
import cz.utb.receptbox.ui.theme.PhotoText
import cz.utb.receptbox.ui.theme.ReceptBoxTheme

/** Karta receptu. featured = true je veľká karta pre "Recept dne". */
@Composable
fun RecipeCard(
    meal: Meal,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    featured: Boolean = false
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(if (featured) 20.dp else 16.dp),
        color = colors.surfaceContainerLowest,
        border = BorderStroke(1.dp, colors.outlineVariant)
    ) {
        Column {
            // Fotka a na nej srdiečko
            Box {
                MealPhoto(
                    modifier = if (featured) {
                        Modifier.height(156.dp)
                    } else {
                        Modifier.aspectRatio(4f / 3f)
                    }
                )
                FavoriteButton(
                    isFavorite = isFavorite,
                    onClick = onFavoriteClick,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(if (featured) 10.dp else 6.dp)
                        .size(if (featured) 44.dp else 36.dp)
                )
            }

            // Názov a popis
            Column(
                modifier = Modifier.padding(
                    horizontal = if (featured) 16.dp else 12.dp,
                    vertical = 12.dp
                ),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = meal.name,
                    style = if (featured) typography.titleMedium else typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = if (featured) {
                        "${meal.category} · ${meal.cuisine} kuchyně"
                    } else {
                        "${meal.category} · ${meal.cuisine}"
                    },
                    style = if (featured) typography.bodyMedium else typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
        }
    }
}

/** Zatiaľ len farebná plocha, neskôr sem príde obrázok z TheMealDB. */
@Composable
private fun MealPhoto(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(PhotoSand),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Foto jídla",
            style = MaterialTheme.typography.bodySmall,
            color = PhotoText
        )
    }
}

/** Srdiečko: plné = recept je v obľúbených. */
@Composable
private fun FavoriteButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier,
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            contentColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = if (isFavorite) "Odebrat z oblíbených" else "Přidat do oblíbených",
            modifier = Modifier.size(20.dp)
        )
    }
}

@Preview(widthDp = 360)
@Composable
private fun RecipeCardPreview() {
    ReceptBoxTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RecipeCard(
                meal = sampleMeals[0],
                isFavorite = false,
                onFavoriteClick = {},
                onClick = {},
                featured = true
            )
            RecipeCard(
                meal = sampleMeals[1],
                isFavorite = true,
                onFavoriteClick = {},
                onClick = {},
                modifier = Modifier.size(width = 158.dp, height = 200.dp)
            )
        }
    }
}