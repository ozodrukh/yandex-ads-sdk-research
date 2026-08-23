package com.ozodrukh.yandexadstest

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastFilteredMap
import com.ozodrukh.yandexadstest.components.CustomYandexIntegration
import com.ozodrukh.yandexadstest.components.DemoCompactNewsCard
import com.ozodrukh.yandexadstest.components.DemoHeroNewsCard
import com.ozodrukh.yandexadstest.components.NativeYandexAdInitialIntegration
import com.ozodrukh.yandexadstest.components.NativeYandexAdWithCachedStated
import com.ozodrukh.yandexadstest.components.YandexAdIntegration
import com.ozodrukh.yandexadstest.ui.theme.DemoAppTheme
import com.yandex.mobile.ads.compose.Banner
import com.yandex.mobile.ads.compose.BannerSize
import java.util.concurrent.atomic.AtomicInteger

private const val HeroCard = 1
private const val CompactCard = 2
private const val AdCard = 3

data class Article(
    val id: String,
    val title: String,
    val imageUrl: String,
    val date: String,
    val category: String,
    val url: String,
)

sealed class FeedItem {
    data class CompactNewsItem(val article: Article) : FeedItem()
    data class HeroNewsItem(val article: Article) : FeedItem()
    data class FeedAdItem(val position: Int) : FeedItem()
}

@Composable
fun AppDemoScreen(modifier: Modifier) {
    val feedItems = remember { DemoStatic.generateRandomFeed(size = 50, repeatAdsEach = 3) }

    val maxWidth = with(LocalDensity.current) {
        LocalResources.current.displayMetrics.widthPixels.toDp()
    }

    val bannerSize = remember(maxWidth) {
        BannerSize.Inline(maxWidth, maxWidth * 9 / 16)
    }

    val adIntegrator: YandexAdIntegration = remember(bannerSize) {
        CustomYandexIntegration(bannerSize)
    }

    val feedAdItems = remember {
        feedItems.fastFilteredMap(
            predicate = { it is FeedItem.FeedAdItem },
            transform = {it as FeedItem.FeedAdItem}
        )
    }

    adIntegrator.PrepareBanners(feedAdItems)

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(vertical = DemoAppTheme.spacing.regular),
        verticalArrangement = Arrangement.spacedBy(DemoAppTheme.spacing.xLargeCompact),
    ) {
        itemsIndexed(
            items = feedItems,
            key = { id, item ->
                when (item) {
                    is FeedItem.HeroNewsItem -> item.article.id
                    is FeedItem.CompactNewsItem -> item.article.id
                    is FeedItem.FeedAdItem -> "ad_$id"
                }
            },
            contentType = { _, item ->
                when (item) {
                    is FeedItem.HeroNewsItem -> HeroCard
                    is FeedItem.CompactNewsItem -> CompactCard
                    is FeedItem.FeedAdItem -> AdCard
                }
            }
        ) { _, item ->
            when (item) {
                is FeedItem.HeroNewsItem ->
                    Column(Modifier.padding(horizontal = DemoAppTheme.spacing.regular)) {
                        DemoHeroNewsCard(
                            imageUrl = item.article.imageUrl,
                            title = item.article.title,
                            date = item.article.date,
                            category = item.article.category
                        )

                        Spacer(Modifier.height(DemoAppTheme.spacing.regular))

                        HorizontalDivider(
                            Modifier.fillMaxWidth(),
                            color = DemoAppTheme.colors.divider
                        )
                    }

                is FeedItem.CompactNewsItem -> {
                    Column(Modifier.padding(horizontal = DemoAppTheme.spacing.regular)) {
                        DemoCompactNewsCard(
                            imageUrl = item.article.imageUrl,
                            title = item.article.title,
                            date = item.article.date,
                            category = item.article.category
                        )

                        Spacer(Modifier.height(DemoAppTheme.spacing.regular))

                        HorizontalDivider(
                            Modifier.fillMaxWidth(),
                            color = DemoAppTheme.colors.divider
                        )
                    }
                }

                is FeedItem.FeedAdItem -> {
                    Box (Modifier.aspectRatio(16/9f).background(Color.LightGray)) {
                        adIntegrator.InlineBanner(item, Modifier.fillMaxWidth())
                    }
                }
            }
        }
    }
}

object DemoStatic {
    fun generateRandomFeed(size: Int, repeatAdsEach: Int): List<FeedItem> {
        if (articles.isEmpty()) return emptyList()

        val idGen = AtomicInteger(0)

        return List(size) { index ->
            val article =
                articles[index % articles.size].copy(id = idGen.incrementAndGet().toString())
            if (index == 0) {
                FeedItem.HeroNewsItem(article)
            } else {
                FeedItem.CompactNewsItem(article)
            }
        }.let { news ->
            if (repeatAdsEach <= 0) return@let news

            val result = mutableListOf<FeedItem>()
            news.forEachIndexed { index, item ->
                result.add(item)
                if ((index + 1) % repeatAdsEach == 0 && (index + 1) < size) {
                    result.add(FeedItem.FeedAdItem(result.size))
                }
            }
            result
        }
    }

    val articles = listOf(
        Article(
            id = "1",
            title = "Two Hours of Sleep Restored in Alzheimer’s Brains in Research Breakthrough",
            imageUrl = "https://www.goodnewsnetwork.org/wp-content/uploads/2026/08/Senior-sleeping-old-aging-eye-mask-sick-in-bed-by-A-C-For-Unsplash-pZVOgkmBM0Y-533x261.jpeg",
            date = "Aug 16, 2026",
            category = "Health",
            url = "https://www.goodnewsnetwork.org/two-hours-of-sleep-restored-in-alzheimers-brains-in-research-breakthrough/",
        ),

        Article(
            id = "2",
            title = "Wendy’s Worker is Going To Yale After His Bosses Fund Scholarship for the Immigrant Who Survived Violence",
            imageUrl = "https://www.goodnewsnetwork.org/wp-content/uploads/2026/08/Wendys-in-Cape-Cod-honors-Thalles-DeSouza-533x261.jpg",
            date = "Aug 16, 2026",
            category = "Inspiring",
            url = "https://www.goodnewsnetwork.org/wendys-worker-is-going-to-yale-after-his-bosses-fund-scholarship-for-the-immigrant-who-survived-violence/",
        ),

        Article(
            id = "3",
            title = "Beating the Heat With a Million Blooming Sunflowers in Breezy Scotland (LOOK)",
            imageUrl = "https://www.goodnewsnetwork.org/wp-content/uploads/2026/08/Blooming-Sunflowers-at-Balgone-Estate-in-Scotland-SWNS.jpeg",
            date = "Aug 15, 2026",
            category = "Inspiring",
            url = "https://www.goodnewsnetwork.org/beat-the-heat-with-a-million-blooming-sunflowers-in-breezy-scotland/",
        ),

        Article(
            id = "4",
            title = "New Radiation-Free Lung Scan Can Spot Disease Sooner in Children – And it’s Much Safer",
            imageUrl = "https://www.goodnewsnetwork.org/wp-content/uploads/2026/08/Image-scanning-MRI-medical-test-by-Getty-Images-For-Unsplash-s_pUpL82WyE-533x261.jpeg",
            date = "Aug 15, 2026",
            category = "Health",
            url = "https://www.goodnewsnetwork.org/new-radiation-free-lung-scan-could-help-doctors-spot-disease-in-children-earlier/",
        ),

        Article(
            id = "5",
            title = "Rescued Orangutans Released Into Isolated Forest Are Now Raising Babies, Creating New Wild Population",
            imageUrl = "https://www.goodnewsnetwork.org/wp-content/uploads/2026/08/Bornean-orangutan-Pongo-pygmaeus-at-Tanjung-Putting-National-Park-by-Thomas-Fuhrmann-CC-BY-SA-4-wikimedia.jpeg",
            date = "Aug 14, 2026",
            category = "Wildlife",
            url = "https://www.goodnewsnetwork.org/rescued-orangutans-released-into-empty-forest-now-raising-babies/",
        ),
    )
}