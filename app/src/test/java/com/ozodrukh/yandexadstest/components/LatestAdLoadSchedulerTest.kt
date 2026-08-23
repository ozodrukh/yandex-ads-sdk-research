package com.ozodrukh.yandexadstest.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LatestAdLoadSchedulerTest {

    @Test
    fun `latest request replaces the pending request`() {
        val scheduler = LatestAdLoadScheduler()
        val requestA = request("A")
        val requestB = request("B")
        val requestC = request("C")
        val loadingA = start(scheduler, requestA)

        assertTrue(
            scheduler.submit(loadingA, requestB, forced = false, attached = true) is
                AdLoadDecision.Wait
        )
        assertTrue(
            scheduler.submit(loadingA, requestC, forced = false, attached = true) is
                AdLoadDecision.Wait
        )

        assertEquals(requestC.requestId, scheduler.pending?.request?.requestId)

        val next = requireNotNull(scheduler.takePending())
        val decision = scheduler.submit(
            currentRequest = loadingA.copy(state = AdLoadingState.Loaded),
            request = next.request,
            forced = next.forced,
            attached = true,
        )

        assertTrue(decision is AdLoadDecision.Start)
        assertEquals(requestC.requestId, (decision as AdLoadDecision.Start).load.request.requestId)
    }

    @Test
    fun `regular duplicate is ignored but forced duplicate is queued`() {
        val scheduler = LatestAdLoadScheduler()
        val requestA = request("A")
        val loadingA = start(scheduler, requestA)

        val duplicate = scheduler.submit(
            loadingA,
            requestA,
            forced = false,
            attached = true,
        )

        assertTrue(duplicate is AdLoadDecision.Ignore)
        assertNull(scheduler.pending)

        val forcedDuplicate = scheduler.submit(
            loadingA,
            requestA,
            forced = true,
            attached = true,
        )

        assertTrue(forcedDuplicate is AdLoadDecision.Wait)
        assertEquals(requestA.requestId, scheduler.pending?.request?.requestId)
        assertTrue(scheduler.pending?.forced == true)
    }

    @Test
    fun `pending request is promoted after failure`() {
        val scheduler = LatestAdLoadScheduler()
        val requestA = request("A")
        val requestB = request("B")
        val loadingA = start(scheduler, requestA)

        scheduler.submit(loadingA, requestB, forced = false, attached = true)
        val next = requireNotNull(scheduler.takePending())
        val decision = scheduler.submit(
            currentRequest = loadingA.copy(state = AdLoadingState.Failed),
            request = next.request,
            forced = next.forced,
            attached = true,
        )

        assertTrue(decision is AdLoadDecision.Start)
        assertEquals(requestB.requestId, (decision as AdLoadDecision.Start).load.request.requestId)
    }

    @Test
    fun `loaded duplicate needs force while failed duplicate can be explicitly retried`() {
        val scheduler = LatestAdLoadScheduler()
        val requestA = request("A")

        val loadedDecision = scheduler.submit(
            currentRequest = requestA.copy(state = AdLoadingState.Loaded),
            request = requestA,
            forced = false,
            attached = true,
        )
        val failedDecision = scheduler.submit(
            currentRequest = requestA.copy(state = AdLoadingState.Failed),
            request = requestA,
            forced = false,
            attached = true,
        )

        assertTrue(loadedDecision is AdLoadDecision.Ignore)
        assertTrue(failedDecision is AdLoadDecision.Start)
    }

    @Test
    fun `reentrant request replaces pending request during terminal callback`() {
        val scheduler = LatestAdLoadScheduler()
        val requestA = request("A")
        val requestB = request("B")
        val requestC = request("C")
        val loadingA = start(scheduler, requestA)

        scheduler.submit(loadingA, requestB, forced = false, attached = true)
        val completedA = loadingA.copy(state = AdLoadingState.Loaded)
        val decision = scheduler.submit(
            completedA,
            requestC,
            forced = false,
            attached = true,
        )

        assertTrue(decision is AdLoadDecision.Wait)
        assertEquals(requestC.requestId, scheduler.pending?.request?.requestId)
    }

    @Test
    fun `detached submission keeps only the latest request as idle`() {
        val scheduler = LatestAdLoadScheduler()
        val requestA = request("A")
        val requestB = request("B")

        scheduler.submit(null, requestA, forced = false, attached = false)
        val decision = scheduler.submit(null, requestB, forced = true, attached = false)

        assertTrue(decision is AdLoadDecision.Detached)
        assertEquals(AdLoadingState.Idle, (decision as AdLoadDecision.Detached).request.state)
        assertEquals(requestB.requestId, scheduler.lastRequested?.request?.requestId)
        assertTrue(scheduler.lastRequested?.forced == true)
        assertNull(scheduler.pending)
    }

    @Test
    fun `forced flag is consumed when request starts`() {
        val scheduler = LatestAdLoadScheduler()
        val requestA = request("A")
        val decision = scheduler.submit(
            currentRequest = null,
            request = requestA,
            forced = true,
            attached = true,
        ) as AdLoadDecision.Start

        scheduler.markStarted(decision.load)

        assertFalse(requireNotNull(scheduler.lastRequested).forced)
    }

    private fun start(
        scheduler: LatestAdLoadScheduler,
        request: YandexAdRequest,
    ): YandexAdRequest {
        val decision = scheduler.submit(
            currentRequest = null,
            request = request,
            forced = false,
            attached = true,
        ) as AdLoadDecision.Start
        scheduler.markStarted(decision.load)
        return request.copy(state = AdLoadingState.Loading)
    }

    private fun request(label: String): YandexAdRequest = newYandexAdRequest(
        adUnitId = "demo-banner-yandex",
        label = label,
    )
}
