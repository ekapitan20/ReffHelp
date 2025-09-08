package com.example.reffhelp.ui.match_new

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.reffhelp.data.ActionType
import com.example.reffhelp.data.DisciplinaryAction
import com.example.reffhelp.data.InMemoryRepository
import com.example.reffhelp.ui.theme.ReffHelpTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewMatchScreen(onSaved: (Long) -> Unit, onBack: () -> Unit) {
    var teamA by remember { mutableStateOf("") }
    var teamB by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }   // npr. "12.09.2025."
    var time by remember { mutableStateOf("") }   // npr. "18:00"
    var location by remember { mutableStateOf("") }
    var referee by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    // Disciplinske mjere – forma jedne mjere
    var fName by remember { mutableStateOf("") }
    var lName by remember { mutableStateOf("") }
    var jersey by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(ActionType.YELLOW) }
    var desc by remember { mutableStateOf("") }

    val actions = remember { mutableStateListOf<DisciplinaryAction>() }

    val canSave = teamA.isNotBlank() && teamB.isNotBlank() && date.isNotBlank() && time.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nova utakmica") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Natrag") }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                Spacer(Modifier.weight(1f))
                Button(onClick = {
                    val id = InMemoryRepository.createMatch(
                        teamA = teamA,
                        teamB = teamB,
                        date = date,
                        time = time,
                        location = location.ifBlank { null },
                        referee = referee.ifBlank { null },
                        notes = notes.ifBlank { null },
                        actions = actions.toList()
                    )
                    onSaved(id)
                }, enabled = canSave) {
                    Text("Spremi utakmicu")
                }
            }
        }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Text("Osnovni podaci", style = MaterialTheme.typography.titleMedium) }
            item { OutlinedTextField(value = teamA, onValueChange = { teamA = it }, label = { Text("Tim A") }, singleLine = true) }
            item { OutlinedTextField(value = teamB, onValueChange = { teamB = it }, label = { Text("Tim B") }, singleLine = true) }
            item { OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Datum (npr. 12.09.2025.)") }, singleLine = true) }
            item { OutlinedTextField(value = time, onValueChange = { time = it }, label = { Text("Vrijeme (npr. 18:00)") }, singleLine = true) }
            item { OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("Lokacija (opcionalno)") }) }
            item { OutlinedTextField(value = referee, onValueChange = { referee = it }, label = { Text("Sudac (opcionalno)") }) }
            item { OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Bilješke (opcionalno)") }) }

            item { Divider() }
            item { Text("Disciplinske mjere", style = MaterialTheme.typography.titleMedium) }

            item { OutlinedTextField(value = fName, onValueChange = { fName = it }, label = { Text("Ime") }, singleLine = true) }
            item { OutlinedTextField(value = lName, onValueChange = { lName = it }, label = { Text("Prezime") }, singleLine = true) }
            item {
                OutlinedTextField(
                    value = jersey, onValueChange = { jersey = it },
                    label = { Text("Broj dresa") }, singleLine = true,
                    //keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }
            item {
                // Jednostavan odabir mjere (dropdown bi bio lijep, ali radi jednostavnosti tri TextButton-a)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = type == ActionType.YELLOW, onClick = { type = ActionType.YELLOW }, label = { Text("Žuti") })
                    FilterChip(selected = type == ActionType.RED, onClick = { type = ActionType.RED }, label = { Text("Crveni") })
                    FilterChip(selected = type == ActionType.WARNING, onClick = { type = ActionType.WARNING }, label = { Text("Upozorenje") })
                }
            }
            item { OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Opis (opcionalno)") }) }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = {
                        val action = DisciplinaryAction(
                            firstName = fName,
                            lastName = lName,
                            jerseyNumber = jersey.toIntOrNull(),
                            type = type,
                            description = desc.ifBlank { null }
                        )
                        actions.add(action)
                        fName = ""; lName = ""; jersey = ""; desc = ""
                        type = ActionType.YELLOW
                    }, enabled = fName.isNotBlank() && lName.isNotBlank()) {
                        Text("Dodaj mjeru")
                    }
                    TextButton(onClick = { actions.clear() }, enabled = actions.isNotEmpty()) { Text("Očisti mjere") }
                }
            }

            if (actions.isNotEmpty()) {
                item { Text("Unesene mjere", style = MaterialTheme.typography.titleMedium) }
                items(actions) { a ->
                    ListItem(
                        headlineContent = { Text("#${a.jerseyNumber ?: "-"} ${a.firstName} ${a.lastName}") },
                        supportingContent = {
                            Text(
                                when (a.type) {
                                    ActionType.YELLOW -> "Žuti karton"
                                    ActionType.RED -> "Crveni karton"
                                    ActionType.WARNING -> "Upozorenje"
                                } + (a.description?.let { " – $it" } ?: "")
                            )
                        }
                    )
                    Divider()
                }
            }

            item { Spacer(Modifier.height(80.dp)) } // mjesto za bottom bar
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun NewMatchPreview() {
    ReffHelpTheme { NewMatchScreen(onSaved = {}, onBack = {}) }
}

