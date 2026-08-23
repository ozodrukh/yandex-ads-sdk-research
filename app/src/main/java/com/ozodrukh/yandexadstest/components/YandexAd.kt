package com.ozodrukh.yandexadstest.components

import android.content.Context
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.Density
import androidx.compose.ui.viewinterop.AndroidView
import com.ozodrukh.yandexadstest.FeedItem
import com.ozodrukh.yandexadstest.R
import com.yandex.mobile.ads.banner.BannerAdEventListener
import com.yandex.mobile.ads.banner.BannerAdSize
import com.yandex.mobile.ads.banner.BannerAdView
import com.yandex.mobile.ads.common.AdRequest
import com.yandex.mobile.ads.common.AdRequestError
import com.yandex.mobile.ads.common.ImpressionData
import com.yandex.mobile.ads.compose.Banner
import com.yandex.mobile.ads.compose.BannerAdState
import com.yandex.mobile.ads.compose.BannerEvents
import com.yandex.mobile.ads.compose.BannerSize
import com.yandex.mobile.ads.compose.rememberBannerAdState
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

sealed class YandexAdIntegration(val adSize: BannerSize) {

    @Composable
    open fun PrepareBanners(ads: List<FeedItem.FeedAdItem>) = Unit

    @Composable
    abstract fun InlineBanner(feedAd: FeedItem.FeedAdItem, modifier: Modifier)
}


class NativeYandexAdInitialIntegration(adSize: BannerSize) : YandexAdIntegration(adSize) {

    @Composable
    override fun InlineBanner(feedAd: FeedItem.FeedAdItem, modifier: Modifier) {
        val bannerState = rememberBannerAdState(adSize, BannerEvents(
            onAdLoaded = {
                Log.d(
                    "YandexAds",
                    "New ad loaded for ${feedAd.position}"
                )
            },
            onImpression = {
                Log.d(
                    "YandexAds",
                    "Impression ${it?.rawData}"
                )
            }
        ))

        LaunchedEffect(bannerState) {
            bannerState.loadAd(AdRequest.Builder("demo-banner-yandex").build())
        }

        Banner(bannerState, modifier)
    }
}

class NativeYandexAdWithCachedStated(adSize: BannerSize) : YandexAdIntegration(adSize) {
    private val bannerStates = hashMapOf<Int, MutableState<BannerAdState?>>()

    @Composable
    override fun PrepareBanners(ads: List<FeedItem.FeedAdItem>) {
        ads.forEach { feedAd ->
            key(feedAd.position) {

                val bannerState: BannerAdState = rememberBannerAdState(adSize, BannerEvents(
                    onAdLoaded = {
                        Log.d(
                            "YandexAds",
                            "New ad loaded for ${feedAd.position}"
                        )
                    },
                    onImpression = {
                        Log.d(
                            "YandexAds",
                            "Impression ${it?.rawData}"
                        )
                    }
                ))

                remember(bannerState) {
                    bannerStates.getOrPut(
                        key = feedAd.position,
                        defaultValue = { mutableStateOf(null) }
                    ).apply {
                        value = bannerState
                    }
                }

                LaunchedEffect(bannerState) {
                    bannerState.loadAd(AdRequest.Builder("demo-banner-yandex").build())
                }
            }
        }

        DisposableEffect(ads) {
            onDispose {
                bannerStates.clear()
            }
        }
    }

    @Composable
    override fun InlineBanner(feedAd: FeedItem.FeedAdItem, modifier: Modifier) {
        val bannerState = remember {
            bannerStates[feedAd.position]
        }

        bannerState?.value?.let {
            Banner(it, modifier)
        }
    }
}


class CustomYandexIntegration(adSize: BannerSize) : YandexAdIntegration(adSize) {
    private val bannerStates = hashMapOf<Int, MutableState<FeedBannerState>>()
    private val eventsSink = BannerEvents(
        onAdLoaded = {
            Log.d("YandexAds", it.toString())
        }
    )

    @Composable
    override fun PrepareBanners(ads: List<FeedItem.FeedAdItem>) {
        ads.forEach { feedAd ->
            key(feedAd.position) {
                val bannerState by remember {
                    bannerStates.getOrPut(
                        key = feedAd.position,
                        defaultValue = {
                            mutableStateOf(FeedBannerState(adSize, eventsSink))
                        }
                    )
                }

                LaunchedEffect(bannerState) {
                    bannerState.requestStateFlow
                        .filterNotNull()
                        .onEach { req ->
                            Log.d(
                                "YandexAds",
                                "${req.requestId} - ${req.label ?: "-"} - ${req.state}"
                            )
                        }
                        .launchIn(this)

                    bannerState.adEvents
                        .onEach { event ->
                            val eventData =
                                (event as? AdEvent.ImpressionEvent)?.let { it.data?.rawData }

                            Log.d(
                                "YandexAds",
                                "${bannerState.requestStateFlow.value?.requestId} - ${bannerState.requestStateFlow.value?.label ?: "-"} - $event - $eventData"
                            )
                        }
                        .launchIn(this)

                    bannerState.loadAd(
                        adRequest = newYandexAdRequest(
                            "demo-banner-yandex",
                            label = "FeedAd-${feedAd.position}"
                        ),
                        forced = true
                    )
                }
            }
        }

        DisposableEffect(ads) {
            onDispose {
                bannerStates.clear()
            }
        }
    }

    @Composable
    override fun InlineBanner(
        feedAd: FeedItem.FeedAdItem,
        modifier: Modifier
    ) {
        val bannerState by remember {
            bannerStates.getValue(feedAd.position)
        }

//        LaunchedEffect(bannerState) {
//            bannerState.loadAd(
//                adRequest = newYandexAdRequest(
//                    "demo-banner-yandex",
//                    label = "FeedAd-${feedAd.position}"
//                ),
//                forced = true
//            )
//        }

        YandexBanner(bannerState, modifier)
    }

}

enum class AdLoadingState {
    Idle,
    Loading,
    Loaded,
    Failed,
}


private interface YandexAdBannerState {
    
}

private data class LoadLease(
    val request: YandexAdRequest,
    val owner: YandexAdBannerState,
)

private class EventsObserver(private val view: BannerAdView) : BannerAdEventListener {
    private val observers = arrayListOf<BannerAdEventListener>()
    var callbackLease: LoadLease? = null
        private set

    fun addObserver(observer: BannerAdEventListener) {
        if (observer !in observers) {
            observers += observer
        }
    }

    fun removeObserver(observer: BannerAdEventListener) {
        observers -= observer
    }

    override fun onAdClicked() {
        observers.forEach { it.onAdClicked() }
    }

    override fun onAdFailedToLoad(error: AdRequestError) {
        notifyLoadFinished(AdLoadingState.Failed) {
            it.onAdFailedToLoad(error)
        }
    }

    override fun onAdLoaded() {
        notifyLoadFinished(AdLoadingState.Loaded) {
            it.onAdLoaded()
        }
    }

    override fun onImpression(impressionData: ImpressionData?) {
        observers.toList().forEach { it.onImpression(impressionData) }
    }

    private fun notifyLoadFinished(
        state: AdLoadingState,
        notify: (BannerAdEventListener) -> Unit,
    ) {
        val finishedLease = view.currentLoadLease?.let { lease ->
            lease.copy(request = lease.request.copy(state = state))
        }

        if (finishedLease != null) {
            view.currentLoadLease = finishedLease
        }

        callbackLease = finishedLease
        try {
            observers.toList().forEach(notify)
        } finally {
            callbackLease = null
        }
    }
}

@Composable
fun YandexBanner(
    state: FeedBannerState,
    modifier: Modifier = Modifier
) {
    if (LocalInspectionMode.current) {
        BannerPreview(modifier)
        return
    }

    AndroidView(
        factory = { context ->
            BannerAdView(context).apply {
                val observers = EventsObserver(this)
                setBannerAdEventListener(observers)

                setTag(R.id.yandex_ads_events_observer, observers)
                currentLoadLease = null
            }
        },
        onReset = { view ->
            state.detachView()
        },
        update = { view ->
            view.setAdSize(resolve(state.adSize, view.context))

            state.attachView(view)
        },
        onRelease = {
            it.setTag(R.id.yandex_ads_events_observer, null)
            it.currentLoadLease = null
            it.destroy()
        },
        modifier = modifier
    )
}

private fun resolve(size: BannerSize, context: Context): BannerAdSize {
    with(Density(context)) {
        return when (size) {
            is BannerSize.Sticky -> BannerAdSize.sticky(
                context,
                width = size.width.roundToPx()
            )

            is BannerSize.Inline -> BannerAdSize.inline(
                context,
                width = size.width.roundToPx(),
                maxHeight = size.maxHeight.roundToPx()
            )
        }
    }
}

@Composable
private fun BannerPreview(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(Color.DarkGray),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Yandex Mobile Ads banner preview",
            style = androidx.compose.ui.text.TextStyle(color = Color.Gray)
        )
    }
}

data class YandexAdRequest(
    val requestId: Uuid,
    val raw: AdRequest,
    val label: String? = null,
    val state: AdLoadingState = AdLoadingState.Idle,
)

sealed class AdEvent {
    data object ClickEvent : AdEvent()
    data class ImpressionEvent(val data: ImpressionData?) : AdEvent()
}

@OptIn(ExperimentalUuidApi::class)
fun newYandexAdRequest(adUnitId: String, label: String? = null): YandexAdRequest {
    val requestId: Uuid = Uuid.generateV7()

    return YandexAdRequest(
        requestId = requestId,
        raw = AdRequest.Builder(adUnitId).build(),
        label = label
    )
}

class FeedBannerState(
    internal val adSize: BannerSize,
    internal var events: BannerEvents
) : YandexAdBannerState {
    internal var bannerView: BannerAdView? = null

    private val _requestState = MutableStateFlow<YandexAdRequest?>(null)
    private val _events = MutableSharedFlow<AdEvent>(
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
        extraBufferCapacity = 1,
    )

    val requestStateFlow = _requestState.asStateFlow()
    val adEvents = _events.asSharedFlow()

    fun loadAd(adRequest: YandexAdRequest, forced: Boolean = false) {
        bannerView?.let { view ->
            if (view.currentAdRequest?.requestId != adRequest.requestId ||
                view.currentAdRequest?.state == AdLoadingState.Failed ||
                view.currentAdRequest?.state == AdLoadingState.Idle ||
                forced
            ) {
                val loadingReq = adRequest.copy(state = AdLoadingState.Loading)
                view.currentLoadLease = LoadLease(loadingReq, this)
                view.loadAd(adRequest.raw)
                _requestState.value = loadingReq
            } else {
                _requestState.value = view.currentAdRequest
            }
        } ?: let {
            _requestState.value = adRequest.copy(state = AdLoadingState.Idle)
        }
    }

    private val eventObserver = object : BannerAdEventListener {
        override fun onAdLoaded() {
            bannerView?.let { view ->
                if (view.currentAdRequest?.requestId == _requestState.value?.requestId) {
                    _requestState.value = view.currentAdRequest
                }

                events.onAdLoaded?.invoke(view.adInfo)
            }
        }

        override fun onAdFailedToLoad(error: AdRequestError) {
            bannerView?.let { view ->
                if (view.currentAdRequest?.requestId == _requestState.value?.requestId) {
                    _requestState.value = view.currentAdRequest
                }

                events.onAdFailedToLoad?.invoke(error)
            }
        }

        override fun onAdClicked() {
            bannerView?.let { view ->
                _events.tryEmit(AdEvent.ClickEvent)

                events.onAdClicked?.invoke()
            }
        }

        override fun onImpression(impressionData: ImpressionData?) {
            bannerView?.let { view ->
                _events.tryEmit(AdEvent.ImpressionEvent(impressionData))

                events.onImpression?.invoke(impressionData)
            }
        }
    }

    internal fun attachView(view: BannerAdView) {
        Log.d("YandexAds", "attached $view - ${view.currentAdRequest?.requestId} " +
                "to ${_requestState.value?.requestId}")

        if (view == bannerView) {
            return
        }

        view.eventsObserver.removeObserver(eventObserver)
        view.eventsObserver.addObserver(eventObserver)

        bannerView = view

        _requestState.value?.let { request ->
            loadAd(request)
        }
    }

    internal fun detachView() {
        bannerView?.eventsObserver?.removeObserver(eventObserver)
        bannerView = null
    }
}

internal data class ScheduledAdLoad(
    val request: YandexAdRequest,
    val forced: Boolean,
)

internal sealed interface AdLoadDecision {
    data class Start(val load: ScheduledAdLoad) : AdLoadDecision
    data class Wait(val activeRequest: YandexAdRequest?) : AdLoadDecision
    data class Ignore(val activeRequest: YandexAdRequest?) : AdLoadDecision
    data class Detached(val request: YandexAdRequest) : AdLoadDecision
}

internal class LatestAdLoadScheduler {
    var lastRequested: ScheduledAdLoad? = null
        private set

    var pending: ScheduledAdLoad? = null
        private set

    fun submit(
        currentRequest: YandexAdRequest?,
        request: YandexAdRequest,
        forced: Boolean,
        attached: Boolean,
    ): AdLoadDecision {
        val load = ScheduledAdLoad(request, forced)
        lastRequested = load

        if (!attached) {
            pending = null
            return AdLoadDecision.Detached(request.copy(state = AdLoadingState.Idle))
        }

        val sameAsCurrent = currentRequest?.requestId == request.requestId
        if (currentRequest?.state == AdLoadingState.Loading) {
            if (sameAsCurrent && !forced) {
                return AdLoadDecision.Ignore(currentRequest)
            }

            pending = load
            return AdLoadDecision.Wait(currentRequest)
        }

        // A pending load remains in the slot while the terminal callback is being
        // delivered. A reentrant loadAd call must replace that slot, not bypass it.
        if (pending != null) {
            if (sameAsCurrent && !forced) {
                return AdLoadDecision.Ignore(currentRequest)
            }

            pending = load
            return AdLoadDecision.Wait(currentRequest)
        }

        if (
            sameAsCurrent &&
            currentRequest.state == AdLoadingState.Loaded &&
            !forced
        ) {
            return AdLoadDecision.Ignore(currentRequest)
        }

        return AdLoadDecision.Start(load)
    }

    fun markStarted(load: ScheduledAdLoad) {
        pending = null
        // forced only affects the next start and must not cause another reload after
        // the already-started request is attached to the same view again.
        lastRequested = load.copy(forced = false)
    }

    fun takePending(): ScheduledAdLoad? = pending.also {
        pending = null
    }
}

class FeedBannerStateWithScheduler(
    internal val adSize: BannerSize,
    internal var events: BannerEvents
): YandexAdBannerState {
    internal var bannerView: BannerAdView? = null

    private val loadScheduler = LatestAdLoadScheduler()

    private val _requestState = MutableStateFlow<YandexAdRequest?>(null)
    private val _events = MutableSharedFlow<AdEvent>(
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
        extraBufferCapacity = 1,
    )

    val requestStateFlow = _requestState.asStateFlow()
    val adEvents = _events.asSharedFlow()

    fun loadAd(adRequest: YandexAdRequest, forced: Boolean = false) {
        submitLoad(ScheduledAdLoad(adRequest, forced), bannerView)
    }

    private val eventObserver = object : BannerAdEventListener {
        override fun onAdLoaded() {
            bannerView?.let { view ->
                val finishedLease = view.eventsObserver.callbackLease ?: return@let
                val adInfo = view.adInfo

                if (view.currentLoadLease == finishedLease) {
                    _requestState.value = finishedLease.request
                }

                if (finishedLease.owner === this@FeedBannerStateWithScheduler) {
                    events.onAdLoaded?.invoke(adInfo)
                }

                startPendingIfPossible(view)
            }
        }

        override fun onAdFailedToLoad(error: AdRequestError) {
            bannerView?.let { view ->
                val finishedLease = view.eventsObserver.callbackLease ?: return@let

                if (view.currentLoadLease == finishedLease) {
                    _requestState.value = finishedLease.request
                }

                if (finishedLease.owner === this@FeedBannerStateWithScheduler) {
                    events.onAdFailedToLoad?.invoke(error)
                }

                startPendingIfPossible(view)
            }
        }

        override fun onAdClicked() {
            bannerView?.let { view ->
                _events.tryEmit(AdEvent.ClickEvent)

                events.onAdClicked?.invoke()
            }
        }

        override fun onImpression(impressionData: ImpressionData?) {
            bannerView?.let { view ->
                _events.tryEmit(AdEvent.ImpressionEvent(impressionData))

                events.onImpression?.invoke(impressionData)
            }
        }
    }

    internal fun attachView(view: BannerAdView) {
        if (view == bannerView) {
            return
        }

        bannerView?.eventsObserver?.removeObserver(eventObserver)
        view.eventsObserver.removeObserver(eventObserver)
        view.eventsObserver.addObserver(eventObserver)

        bannerView = view

        val nextLoad = loadScheduler.takePending() ?: loadScheduler.lastRequested
        if (nextLoad != null) {
            submitLoad(nextLoad, view)
        } else {
            view.currentAdRequest?.let { request ->
                _requestState.value = request
            }
        }
    }

    internal fun detachView() {
        bannerView?.eventsObserver?.removeObserver(eventObserver)
        bannerView = null
    }

    private fun submitLoad(load: ScheduledAdLoad, view: BannerAdView?) {
        when (
            val decision = loadScheduler.submit(
                currentRequest = view?.currentAdRequest,
                request = load.request,
                forced = load.forced,
                attached = view != null,
            )
        ) {
            is AdLoadDecision.Start -> startLoad(view!!, decision.load)
            is AdLoadDecision.Wait -> {
                decision.activeRequest?.let { _requestState.value = it }
            }

            is AdLoadDecision.Ignore -> {
                decision.activeRequest?.let { _requestState.value = it }
            }

            is AdLoadDecision.Detached -> {
                _requestState.value = decision.request
            }
        }
    }

    private fun startLoad(view: BannerAdView, load: ScheduledAdLoad) {
        val loadingRequest = load.request.copy(state = AdLoadingState.Loading)

        loadScheduler.markStarted(load)
        view.currentLoadLease = LoadLease(loadingRequest, this)
        _requestState.value = loadingRequest
        view.loadAd(load.request.raw)
    }

    private fun startPendingIfPossible(view: BannerAdView) {
        if (view !== bannerView || view.currentAdRequest?.state == AdLoadingState.Loading) {
            return
        }

        val pendingLoad = loadScheduler.takePending() ?: return
        submitLoad(pendingLoad, view)
    }
}

private val BannerAdView.eventsObserver: EventsObserver
    get() = getTag(R.id.yandex_ads_events_observer) as EventsObserver

private var BannerAdView.currentLoadLease: LoadLease?
    get() = getTag(R.id.yandex_requested_ad) as LoadLease?
    set(value) {
        setTag(R.id.yandex_requested_ad, value)
    }

private val BannerAdView.currentAdRequest: YandexAdRequest?
    get() = currentLoadLease?.request
