package com.en1y.alias.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.edit
import androidx.lifecycle.ViewModel
import com.en1y.alias.data.saved.SavedGame
import com.en1y.alias.data.saved.SavedGameSetting
import com.en1y.alias.data.saved.SavedTeamManager
import kotlinx.serialization.json.Json

class Game : ViewModel() { // ViewModel lets the game survive activity recreate

    var settings = GameSetting()
    val teamManager get() = settings.tm
    var isGameActive by mutableStateOf(false)

    private var words: List<List<String>> = emptyList()
    var teamsOrder = mutableListOf<Team>()
    var preferences: SharedPreferences? = null

    var currentRound by mutableStateOf<Round?>(null)
        private set

    fun init(context: Context) {
        preferences = context.getSharedPreferences("game", Context.MODE_PRIVATE)
    }

    fun start(words: List<List<String>>) {
        this.words = words
        if (!isGameActive) teamsOrder = teamManager.teams.toMutableList()
        currentRound = null
        isGameActive = true
        save()
    }

    fun reset(words: List<List<String>>) {
        this.words = words
        teamsOrder = teamManager.teams.toMutableList()
        settings.tm.teams.forEach {
            it.points = 0
            it.roundNum = 0
        }
        currentRound = null
        isGameActive = false
        save()
    }

    fun getCurrentTeam(): Team = teamsOrder[0]

    fun createRound(): Round {
        val round = Round(
            words = words,
            gameSetting = settings,
            currentTeam = getCurrentTeam()
        )
        currentRound = round
        save()
        return round
    }

    fun endRound() {
        currentRound?.commit()
        teamsOrder.add(teamsOrder.removeAt(0))
        save()
    }

    fun gameOver(): Team? {
        val points = mutableListOf<Int>()
        val rounds = mutableSetOf<Int>()
        teamsOrder.forEach { points.add(it.points); rounds.add(it.roundNum) }
        if (rounds.size != 1) return null

        val max = points.max()
        if (max < settings.wordsWinCondition) return null
        if (points.count { it == max } > 1) return null
        save()
        return teamsOrder[points.indexOf(max)]
    }

    fun getRound(): Int {
        val rounds = mutableSetOf<Int>()
        teamsOrder.forEach { rounds.add(it.roundNum) }
        var min = Int.MAX_VALUE
        rounds.forEach { min = Math.min(min, it) }
        return min + 1
    }

    fun removeTeam(team: Team? = null) {
        if (!isGameActive) {
            if (team == null) teamManager.removeTeam()
            else teamManager.removeTeam(team)
        }
        save()
    }

    fun addTeam() {
        if (isGameActive) {
            val minPoints = teamManager.teams.minOfOrNull { it.points } ?: 0
            val minRounds = teamManager.teams.minOfOrNull { it.roundNum } ?: 0

            val newTeam = teamManager.addTeam() ?: return
            newTeam.roundNum = minRounds
            newTeam.points = minPoints
            teamsOrder.add(teamsOrder.indexOfLast { it.roundNum == minRounds } + 1, newTeam)
        } else teamManager.addTeam()
        save()
    }

    fun save() {
        val g = this
        preferences?.edit {
            putString("teamManager", Json.encodeToString(SavedTeamManager.convertTo(teamManager)))
            putString("gameSettings", Json.encodeToString(SavedGameSetting.convertTo(settings)))
            putString("game", Json.encodeToString(SavedGame.convertTo(g)))
        }
    }
}
