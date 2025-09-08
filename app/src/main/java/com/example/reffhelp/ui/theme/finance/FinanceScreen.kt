package com.example.reffhelp.ui.theme.finance

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinanceScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Financije utakmica") }) }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("Popis utakmica ")
            Text("✓ Označi plaćeno / nije plaćeno")
            Text("Cjenik: Sudijska taksa 50€")
        }
    }
}

@Preview
@Composable
fun FinancePreview() {
    FinanceScreen({})
}
