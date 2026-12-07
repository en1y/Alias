package com.en1y.alias.data.saved

import com.en1y.alias.data.Team
import com.en1y.alias.data.TeamInfo
import kotlinx.serialization.Serializable

@Serializable
class SavedTeam(
    val info: TeamInfo,
    val points: Int,
    val roundNum: Int
) {
    companion object {
        fun convertTo(team: Team): SavedTeam {
            return SavedTeam(team.info, team.points, team.roundNum)
        }

        fun convertFrom(savedTeam: SavedTeam): Team {
            val t = Team(savedTeam.info)
            t.points = savedTeam.points
            t.roundNum = savedTeam.roundNum
            return t
        }
    }
}