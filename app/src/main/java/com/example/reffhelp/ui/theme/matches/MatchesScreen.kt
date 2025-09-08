package com.example.reffhelp.ui.theme.matches


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchesScreen(onOpenDetails: (Long) -> Unit, onBack: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Moje utakmice") }) }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("Lista utakmica")
            Button(onClick = { onOpenDetails(1L) }) { Text("Otvori detalje") }
        }
    }
}

@Preview
@Composable
fun MatchesPreview() {
    MatchesScreen({}, {})
}
