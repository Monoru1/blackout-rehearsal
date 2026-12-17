package com.pico.spatialui.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.math.Vector3
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.content.SpatialView
import com.pico.spatial.ui.foundation.dsl.DefaultStage
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope
import com.ryadsaka.blackout.engine.Recovery

fun mainApp(scope: SpatialAppScope) = with(scope) {
    DefaultStage { PicoTheme { IncidentStage() } }
}

@Composable private fun Label(text: String, size: Int = 24, color: Color = Color(0xFFF4EAD6)) {
    BasicText(text, style = TextStyle(color = color, fontSize = size.sp))
}

@Composable private fun IncidentStage() {
    var state by remember { mutableStateOf(Recovery.initial()) }
    val locations = remember {
        linkedMapOf(
            "vault" to Vector3(-1.3f, 1.3f, -3.0f),
            "identity" to Vector3(0f, 1.3f, -3.35f),
            "dispatch" to Vector3(1.3f, 1.3f, -3.0f),
            "clock" to Vector3(0f, 2.0f, -3.0f),
        )
    }
    SpatialView(modifier = Modifier.fillMaxSize(), initial = { content, panels ->
        locations.forEach { (id, position) ->
            val anchor = Entity()
            checkNotNull(anchor.components[TransformComponent::class.java]).setPosition(position)
            anchor.addChild(checkNotNull(panels.entity(id)))
            content.addEntity(anchor)
        }
    }, attachments = {
        AttachmentPanel("clock", size = IntSize(650, 310)) {
            Column(Modifier.fillMaxSize().background(Color(0xFF141C20)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Label("BLACKOUT REHEARSAL · T+${state.minute} min")
                Label("${Recovery.verdict(state)} · target 10 min", 18)
                Label(state.log.lastOrNull()?.detail ?: "Restore emergency dispatch within 10 minutes.", 16)
                BasicText("Reset drill", Modifier.clickable { state = Recovery.initial() }.padding(8.dp), style = TextStyle(color = Color(0xFFF6BF66), fontSize = 20.sp))
            }
        }
        Recovery.stations.forEach { station ->
            AttachmentPanel(station.id, size = IntSize(375, 245)) {
                val status = state.statuses.getValue(station.id)
                val enabled = status != "verified" && state.statuses["dispatch"] != "verified"
                val accent = when (status) {
                    "verified" -> Color(0xFFACD99B)
                    "blocked" -> Color(0xFFED9478)
                    else -> Color(0xFFF6BF66)
                }
                val dependency = station.needs.firstOrNull()?.let { dependencyId -> Recovery.stations.first { it.id == dependencyId }.name }
                Column(Modifier.fillMaxSize().background(Color(0xFF1A2429)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Label(station.name)
                    Label(status.uppercase(), 18, accent)
                    Label(dependency?.let { "Requires $it" } ?: "No upstream dependency", 16)
                    BasicText(
                        if (status == "verified") station.proof else "Restore · ${station.duration} min",
                        Modifier.clickable(enabled = enabled) { state = Recovery.restore(state, station.id) }.padding(8.dp),
                        style = TextStyle(color = accent, fontSize = 20.sp),
                    )
                }
            }
        }
    })
}
