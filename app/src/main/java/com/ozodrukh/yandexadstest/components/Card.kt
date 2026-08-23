package com.ozodrukh.yandexadstest.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter
import com.ozodrukh.yandexadstest.ui.theme.DemoAppTheme
import com.revenuecat.placeholder.PlaceholderDefaults
import com.revenuecat.placeholder.placeholder

@Composable
fun HeroNewsCardSkeleton(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .aspectRatio(3 / 2f)
                .placeholder(
                    enabled = true,
                    highlight = PlaceholderDefaults.shimmer,
                    color = DemoAppTheme.colors.surfaceOverlay,
                    shape = RoundedCornerShape(DemoAppTheme.shapes.small)
                ),
        )

        Spacer(Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .height(12.dp)
                .fillMaxWidth()
                .placeholder(
                    enabled = true,
                    highlight = PlaceholderDefaults.shimmer,
                    shape = RoundedCornerShape(DemoAppTheme.shapes.small),
                    color = DemoAppTheme.colors.surfaceOverlay
                ),
        )

        Spacer(Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .height(12.dp)
                .fillMaxWidth(0.85f)
                .placeholder(
                    enabled = true,
                    highlight = PlaceholderDefaults.shimmer,
                    shape = RoundedCornerShape(DemoAppTheme.shapes.small),
                    color = DemoAppTheme.colors.surfaceOverlay
                ),
        )

        Spacer(Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .height(12.dp)
                .fillMaxWidth(0.6f)
                .placeholder(
                    enabled = true,
                    highlight = PlaceholderDefaults.shimmer,
                    shape = RoundedCornerShape(DemoAppTheme.shapes.small),
                    color = DemoAppTheme.colors.surfaceOverlay
                ),
        )

        Spacer(Modifier.height(24.dp))

        Row(Modifier) {
            Box(
                modifier = Modifier
                    .height(DemoAppTheme.shapes.small)
                    .weight(1f)
                    .placeholder(
                        enabled = true,
                        highlight = PlaceholderDefaults.shimmer,
                        color = DemoAppTheme.colors.surfaceOverlay,
                        shape = RoundedCornerShape(DemoAppTheme.shapes.small)
                    ),
            )

            Spacer(Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .height(DemoAppTheme.shapes.small)
                    .weight(1f)
                    .placeholder(
                        enabled = true,
                        highlight = PlaceholderDefaults.shimmer,
                        color = DemoAppTheme.colors.surfaceOverlay,
                        shape = RoundedCornerShape(DemoAppTheme.shapes.small)
                    ),
            )

            Spacer(Modifier.weight(3f))
        }
    }
}

@PreviewLightDark
@Composable
private fun PreviewSkeleton() {
    DemoAppTheme {
        Surface {
            Column(Modifier.padding(16.dp)) {
                HeroNewsCardSkeleton()
                Spacer(Modifier.height(24.dp))
                CompactNewsCardSkeleton()
            }
        }
    }
}

@Composable
fun DemoAsyncImage(
    imageUrl: String,
    modifier: Modifier = Modifier,
    thumbnail: String? = null,
    title: String? = null,
    shape: Shape = RoundedCornerShape(DemoAppTheme.shapes.small),
) {
    AsyncImage(
        model = imageUrl,
        placeholder = if (thumbnail == null) {
            ColorPainter(DemoAppTheme.colors.surfaceOverlay)
        } else {
            rememberAsyncImagePainter(
                thumbnail,
                placeholder = ColorPainter(DemoAppTheme.colors.surfaceOverlay)
            )
        },
        modifier = modifier
            .aspectRatio(3 / 2f)
            .clip(shape),
        contentDescription = title
    )
}

@Composable
fun DemoHeroNewsCard(
    imageUrl: String,
    title: String,
    date: String,
    category: String,
    modifier: Modifier = Modifier,
    thumbnail: String? = null,
    isSaved: Boolean = false,
    isSavePending: Boolean = false,
    onShare: () -> Unit = {},
    onSave: () -> Unit = {},
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

            AsyncImage(
                model = imageUrl,
                contentScale = ContentScale.Crop,
                placeholder = if (thumbnail == null) {
                    ColorPainter(DemoAppTheme.colors.surfaceOverlay)
                } else {
                    rememberAsyncImagePainter(
                        thumbnail,
                        placeholder = ColorPainter(DemoAppTheme.colors.surfaceOverlay)
                    )
                },
                modifier = Modifier
                    .aspectRatio(3 / 2f)
                    .clip(RoundedCornerShape(DemoAppTheme.shapes.small)),
                contentDescription = title
            )
            Column(
                modifier = Modifier.padding(top = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    modifier = Modifier,
                    text = title,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.titleLarge,
                    color = DemoAppTheme.colors.textPrimary
                )

                NewsMetadata(
                    date = date,
                    category = category,
                    isSaved = isSaved,
                    isSavePending = isSavePending,
                    onShare = onShare,
                    onSave = onSave,
                    modifier = Modifier,
                )
            }
        }
    }
}

@Composable
fun CompactNewsCardSkeleton(
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Column(Modifier.weight(2f)) {
                Box(
                    modifier = Modifier
                        .height(12.dp)
                        .fillMaxWidth()
                        .placeholder(
                            enabled = true,
                            highlight = PlaceholderDefaults.shimmer,
                            shape = RoundedCornerShape(DemoAppTheme.shapes.small),
                            color = DemoAppTheme.colors.surfaceOverlay
                        ),
                )

                Spacer(Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .height(12.dp)
                        .fillMaxWidth(0.85f)
                        .placeholder(
                            enabled = true,
                            highlight = PlaceholderDefaults.shimmer,
                            shape = RoundedCornerShape(DemoAppTheme.shapes.small),
                            color = DemoAppTheme.colors.surfaceOverlay
                        ),
                )

                Spacer(Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .height(12.dp)
                        .fillMaxWidth(0.6f)
                        .placeholder(
                            enabled = true,
                            highlight = PlaceholderDefaults.shimmer,
                            shape = RoundedCornerShape(DemoAppTheme.shapes.small),
                            color = DemoAppTheme.colors.surfaceOverlay
                        ),
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(3 / 2f)
                    .placeholder(
                        enabled = true,
                        highlight = PlaceholderDefaults.shimmer,
                        color = DemoAppTheme.colors.surfaceOverlay,
                        shape = RoundedCornerShape(DemoAppTheme.shapes.small)
                    ),
            )
        }

        Spacer(Modifier.height(16.dp))

        Row(Modifier) {
            Box(
                modifier = Modifier
                    .height(DemoAppTheme.shapes.small)
                    .weight(1f)
                    .placeholder(
                        enabled = true,
                        highlight = PlaceholderDefaults.shimmer,
                        color = DemoAppTheme.colors.surfaceOverlay,
                        shape = RoundedCornerShape(DemoAppTheme.shapes.small)
                    ),
            )

            Spacer(Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .height(DemoAppTheme.shapes.small)
                    .weight(1f)
                    .placeholder(
                        enabled = true,
                        highlight = PlaceholderDefaults.shimmer,
                        color = DemoAppTheme.colors.surfaceOverlay,
                        shape = RoundedCornerShape(DemoAppTheme.shapes.small)
                    ),
            )

            Spacer(Modifier.weight(3f))
        }
    }
}

@Composable
fun DemoCompactNewsCard(
    imageUrl: String?,
    title: String,
    date: String,
    category: String,
    modifier: Modifier = Modifier,
    thumbnail: String? = null,
    isSaved: Boolean = false,
    isSavePending: Boolean = false,
    onShare: () -> Unit = {},
    onSave: () -> Unit = {},
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    modifier = Modifier.weight(2f),
                    text = title,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    style = DemoAppTheme.textRoles.cardCompactTitle,
                    color = DemoAppTheme.colors.textPrimary
                )

                if (imageUrl != null) {
                    AsyncImage(
                        model = imageUrl,
                        contentScale = ContentScale.Crop,
                        placeholder = if (thumbnail == null) {
                            ColorPainter(DemoAppTheme.colors.surfaceOverlay)
                        } else {
                            rememberAsyncImagePainter(
                                thumbnail,
                                placeholder = ColorPainter(DemoAppTheme.colors.surfaceOverlay)
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(3 / 2f)
                            .clip(RoundedCornerShape(DemoAppTheme.shapes.small)),
                        contentDescription = title
                    )
                }
            }

            NewsMetadata(
                date = date,
                category = category,
                isSaved = isSaved,
                isSavePending = isSavePending,
                onShare = onShare,
                onSave = onSave,
                modifier = Modifier,
            )
        }
    }
}

@Composable
private fun NewsMetadata(
    date: String,
    category: String,
    isSaved: Boolean,
    isSavePending: Boolean,
    onShare: () -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = String.format("%s | %s", date, category),
            style = DemoAppTheme.textRoles.inputText,
            color = DemoAppTheme.colors.textSecondary
        )
    }
}
