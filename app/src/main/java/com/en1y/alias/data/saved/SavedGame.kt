package com.en1y.alias.data.saved

import com.en1y.alias.data.Game
import com.en1y.alias.data.GameSetting
import kotlinx.serialization.Serializable

@Serializable
class SavedGame(
    val isGameActive: Boolean,
    val teamsOrder: List<SavedTeam>
) {
    companion object {
        fun convertTo(game: Game): SavedGame {
            return SavedGame(game.isGameActive, game.teamsOrder.map { SavedTeam.convertTo(it) })
        }

        fun convertFrom(
            savedGame: SavedGame,
            gameSetting: GameSetting
        ): Game {
            val g = Game()
            g.settings = gameSetting
            g.isGameActive = savedGame.isGameActive
            g.teamsOrder = savedGame.teamsOrder.map {
                gameSetting.tm.teams.first {s -> it.info == s.info }
            }.toMutableList()
            return g
        }
    }
}