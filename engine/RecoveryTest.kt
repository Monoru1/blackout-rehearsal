package com.ryadsaka.blackout.engine

import org.junit.Assert.assertEquals
import org.junit.Test

class RecoveryTest {
    private fun run(vararg ids: String) = ids.fold(Recovery.initial(), Recovery::restore)

    @Test fun cleanOrderMeetsObjectiveAtT8() {
        val state = run("vault", "identity", "dispatch")
        assertEquals(8, state.minute)
        assertEquals("OBJECTIVE MET", Recovery.verdict(state))
    }

    @Test fun earlyDispatchIsDeniedThenMissesAtT11() {
        val denied = run("dispatch")
        assertEquals(3, denied.minute)
        assertEquals("blocked", denied.statuses["dispatch"])
        assertEquals("Waiting for Identity Core. Retry cost: 3 minutes.", denied.log.last().detail)
        val state = run("dispatch", "vault", "identity", "dispatch")
        assertEquals(11, state.minute)
        assertEquals("OBJECTIVE MISSED", Recovery.verdict(state))
    }

    @Test fun resetClearsAllEvents() {
        val reset = Recovery.initial()
        assertEquals(0, reset.minute)
        assertEquals(emptyList<Event>(), reset.log)
        assertEquals(setOf("offline"), reset.statuses.values.toSet())
    }

    @Test fun inputsAfterRecoveryAreIgnored() {
        val done = run("vault", "identity", "dispatch")
        assertEquals(done, Recovery.restore(done, "vault"))
    }
}
