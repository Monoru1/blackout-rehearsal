package com.ryadsaka.blackout.engine

fun main() {
    generateSequence(::readLine).forEach { line ->
        val state = line.split(',').filter(String::isNotEmpty).fold(Recovery.initial(), Recovery::restore)
        val states = Recovery.stations.joinToString(",") { state.statuses.getValue(it.id) }
        val events = state.log.joinToString(",") { "${it.minute}:${it.id}:${it.kind}" }
        val details = state.log.joinToString("|", transform = Event::detail)
        println(listOf(line, state.minute, Recovery.verdict(state), states, events, details).joinToString("\t"))
    }
}
