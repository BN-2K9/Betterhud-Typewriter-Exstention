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
@Entry("show_hud_cinematic", "Show a hud element with a selected string.", Colors.GREEN, "material-symbols:hide")
class ShowHudCinematicEntry (
    override val id: String = "",
    override val name: String = "",
    override val criteria: List<Criteria> = emptyList(),
    @Segments(Colors.BLUE, "material-symbols:cinematic-blur")
    val segments: List<ShowHudSegment> = emptyList(),
) : CinematicEntry {
    override fun create(player: Player): CinematicAction {
        return ShowHudCinematicAction(player, entry = this)
    }
}

data class ShowHudSegment(
    override val startFrame: Int = 0,
    override val endFrame: Int = 0,
    val hudId: String = "",
    val hideOnDoneAgain: Boolean = false,
) : Segment

class ShowHudCinematicAction (
    val player: Player,
    entry: ShowHudCinematicEntry,
) : SimpleCinematicAction<ShowHudSegment>() {
    override val segments: List<ShowHudSegment> = entry.segments

    override suspend fun startSegment(segment: ShowHudSegment) {
        super.startSegment(segment)

        val betterHud = BetterHudAPI.inst()
        val hudPlayer = betterHud.playerManager.getHudPlayer(player.uniqueId)

        val hud = betterHud.hudManager.getHud(segment.hudId)
        if (hud != null && hudPlayer != null) {
            hud.add(hudPlayer)
        }
    }

    override suspend fun tickSegment(segment: ShowHudSegment, frame: Int) {
        super.tickSegment(segment, frame)
    }

    override suspend fun stopSegment(segment: ShowHudSegment) {
        super.stopSegment(segment)

        val betterHud = BetterHudAPI.inst()
        val hudPlayer = betterHud.playerManager.getHudPlayer(player.uniqueId)

        val hud = betterHud.hudManager.getHud(segment.hudId)
        if (hud != null && hudPlayer != null && segment.hideOnDoneAgain) {
            hud.remove(hudPlayer)
        }
    }
}