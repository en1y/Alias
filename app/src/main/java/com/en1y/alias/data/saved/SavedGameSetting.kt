package com.en1y.alias.data.saved

import com.en1y.alias.data.GameSetting
import com.en1y.alias.data.WordPack
import com.en1y.alias.manager.TeamManager
import kotlinx.serialization.Serializable

@Serializable
class SavedGameSetting(
    val wordPacks: Set<WordPack>,
    val timePerRound: Int,
    val wordsWinCondition: Int,
    val lastWordCanBeGuessed: Boolean,
    val skippedWordSubtractsPoints: Boolean,
    val wordForms: Boolean
) {
    companion object{
        fun convertTo(gameSetting: GameSetting): SavedGameSetting {
            return SavedGameSetting(
                gameSetting.wordPacks,
                gameSetting.timePerRound,
                gameSetting.wordsWinCondition,
                gameSetting.lastWordCanBeGuessed,
                gameSetting.skippedWordSubtractsPoints,
                gameSetting.wordForms,
            )
        }
        fun convertFrom(savedGameSetting: SavedGameSetting, teamManager: TeamManager): GameSetting {
            val gs = GameSetting(teamManager)
            gs.wordPacks = savedGameSetting.wordPacks
            gs.timePerRound = savedGameSetting.timePerRound
            gs.wordsWinCondition = savedGameSetting.wordsWinCondition
            gs.lastWordCanBeGuessed = savedGameSetting.lastWordCanBeGuessed
            gs.skippedWordSubtractsPoints = savedGameSetting.skippedWordSubtractsPoints
            gs.wordForms = savedGameSetting.wordForms
            return gs
        }
    }
}