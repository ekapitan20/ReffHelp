package com.example.reffhelp.data

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf

object InMemoryRepository {
    private var nextId = 1L
    private val _matches = mutableStateListOf<Match>()
    private val _payments = mutableStateMapOf<Long, Payment>()

    val matches: List<Match> get() = _matches
    fun getMatch(id: Long): Match? = _matches.find { it.id == id }

    fun createMatch(
        teamA: String,
        teamB: String,
        date: String,
        time: String,
        location: String?,
        referee: String?,
        notes: String?,
        actions: List<DisciplinaryAction>
    ): Long {
        val id = nextId++
        val match = Match(
            id = id,
            teamA = teamA,
            teamB = teamB,
            date = date,
            time = time,
            location = location,
            referee = referee,
            notes = notes,
            actions = actions
        )
        _matches.add(0, match)
        _payments[id] = Payment(matchId = id, club = teamA, amountEur = 50, paid = false)
        return id
    }

    fun togglePaid(matchId: Long, paid: Boolean) {
        val p = _payments[matchId] ?: return
        _payments[matchId] = p.copy(paid = paid)
    }

    fun paymentFor(matchId: Long): Payment? = _payments[matchId]
}
