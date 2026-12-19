package com.bn2k9.itemsaddertypewriterexstention.cinematicentries

import com.typewritermc.core.books.pages.Colors
import com.typewritermc.core.extension.annotations.Entry
import com.typewritermc.core.extension.annotations.Segments
import com.typewritermc.engine.paper.entry.Criteria
import com.typewritermc.engine.paper.entry.entries.CinematicAction
import com.typewritermc.engine.paper.entry.entries.CinematicEntry
import com.typewritermc.engine.paper.entry.entries.Segment
import com.typewritermc.engine.paper.entry.temporal.SimpleCinematicAction
import kr.toxicity.hud.api.BetterHudAPI
import org.bukkit.entity.Player

// The Entry object of the cinematic entry.
@Entry("hide_hud_cinematic", "Hide a hud element with a selected string.", Colors.ORANGE, "material-symbols:hide")
class HideHudCinematicEntry (
    override val id: String = "",
    override val name: String = "",
    override val criteria: List<Criteria> = emptyList(),
    @Segments(Colors.BLUE, "material-symbols:cinematic-blur")
    val segments: List<HideHudSegment> = emptyList(),
) : CinematicEntry {
    override fun create(player: Player): CinematicAction {
        return HideHudCinematicAction(player, entry = this)
    }
}

data class HideHudSegment(
    override val startFrame: Int = 0,
    override val endFrame: Int = 0,
    val hudId: String = "",
    val showOnDoneAgain: Boolean = false,
) : Segment

class HideHudCinematicAction (
    val player: Player,
    entry: HideHudCinematicEntry,
) : SimpleCinematicAction<HideHudSegment>() {
    override val segments: List<HideHudSegment> = entry.segments

    override suspend fun startSegment(segment: HideHudSegment) {
        super.startSegment(segment) // Keep this
        // Called when a segment starts
        val betterHud = BetterHudAPI.inst()
        val hudPlayer = betterHud.playerManager.getHudPlayer(player.uniqueId)

        val hud = betterHud.hudManager.getHud(segment.hudId)
        if (hud != null && hudPlayer != null) {
            hud.remove(hudPlayer)
        }
    }

    override suspend fun tickSegment(segment: HideHudSegment, frame: Int) {
        super.tickSegment(segment, frame) // Keep this
        // Called every tick while the segment is active
        // Will always be called after startSegment and never after stopSegment

        // The `frame` parameter is not necessarily next frame: `frame != old(frame)+1`
    }

    override suspend fun stopSegment(segment: HideHudSegment) {
        super.stopSegment(segment) // Keep this
        // Called when the segment ends
        // Will also be called if the cinematic is stopped early
        val betterHud = BetterHudAPI.inst()
        val hudPlayer = betterHud.playerManager.getHudPlayer(player.uniqueId)

        val hud = betterHud.hudManager.getHud(segment.hudId)
        if (hud != null && hudPlayer != null && segment.showOnDoneAgain) {
            hud.add(hudPlayer)
        }
    }
}