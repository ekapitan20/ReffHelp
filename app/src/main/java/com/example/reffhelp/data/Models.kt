package com.example.reffhelp.data

data class Match(
    val id: Long,
    val teamA: String,
    val teamB: String,
    val date: String,
    val time: String,     // "18:00"
    val location: String?,
    val referee: String?,
    val notes: String?,
    val actions: List<DisciplinaryAction> = emptyList(), // mjere
    val resultA: Int? = null,
    val resultB: Int? = null
)

data class DisciplinaryAction(
    val firstName: String,
    val lastName: String,
    val jerseyNumber: Int?,
    val type: ActionType,
    val description: String?
)

enum class ActionType { YELLOW, RED, WARNING }

data class Payment(
    val matchId: Long,
    val club: String,   // koji klub je dužan (npr. teamA ili teamB)
    val amountEur: Int = 50,
    val paid: Boolean = false
)
