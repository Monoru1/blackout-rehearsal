package com.ryadsaka.blackout.engine

data class Station(val id: String, val name: String, val zone: String, val duration: Int, val needs: List<String>, val proof: String)
data class Event(val minute: Int, val id: String, val kind: String, val detail: String)
data class State(val minute: Int, val statuses: Map<String, String>, val log: List<Event>)

object Recovery {
    const val objective = 10
    val stations = listOf(
        Station("vault", "Backup Vault", "LEFT PORTAL", 3, emptyList(), "Snapshot verified"),
        Station("identity", "Identity Core", "FAR FIELD", 2, listOf("vault"), "Test sign-in passed"),
        Station("dispatch", "Dispatch", "RIGHT PORTAL", 3, listOf("identity"), "Test message delivered")
    )
    private val byId = stations.associateBy(Station::id)
    fun initial() = State(0, stations.associate { it.id to "offline" }, emptyList())
    fun restore(state: State, id: String): State {
        val station = byId[id] ?: return state
        if (state.statuses[id] == "verified" || state.statuses["dispatch"] == "verified") return state
        val missing = station.needs.firstOrNull { state.statuses[it] != "verified" }
        val minute = state.minute + if (missing != null) 3 else station.duration
        val event = if (missing == null) Event(minute, id, "verified", station.proof)
        else Event(minute, id, "blocked", "Waiting for ${byId.getValue(missing).name}. Retry cost: 3 minutes.")
        return State(minute, state.statuses + (id to event.kind), state.log + event)
    }
    fun verdict(state: State) = when {
        state.statuses["dispatch"] != "verified" -> "RECOVERY IN PROGRESS"
        state.minute <= objective -> "OBJECTIVE MET"
        else -> "OBJECTIVE MISSED"
    }
}
