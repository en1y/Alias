package com.en1y.alias.data.saved

import com.en1y.alias.manager.TeamManager
import kotlinx.serialization.Serializable

@Serializable
class SavedTeamManager(
    val teams: List<SavedTeam>
) {
    companion object {
        fun convertTo(teamManager: TeamManager): SavedTeamManager {
            return SavedTeamManager(teamManager.teams.map { SavedTeam.convertTo(it) })
        }

        fun convertFrom(savedTeamManager: SavedTeamManager): TeamManager {
            val tm = TeamManager().apply { teams.clear() }
            savedTeamManager.teams.forEach {
                tm.addTeam(SavedTeam.convertFrom(it))
            }
            return tm
        }
    }
}