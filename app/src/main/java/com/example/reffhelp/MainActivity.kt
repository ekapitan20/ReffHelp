package com.example.reffhelp.ui.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.reffhelp.ui.theme.ReffHelpTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNewMatch: () -> Unit,
    onMyMatches: () -> Unit,
    onFinance: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Reff Help") }) }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Bok Beta!", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Odaberi radnju:",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            MenuButton("Nova utakmica", Icons.Filled.Add, onNewMatch)
            MenuButton("Moje utakmice", Icons.AutoMirrored.Filled.List, onMyMatches)
            MenuButton("Financije utakmica", Icons.Filled.AttachMoney, onFinance)

            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                AssistChip(onClick = { /* TODO: Postavke (Fragment) */ }, label = { Text("Postavke") })
                AssistChip(onClick = { /* TODO: Pomoć */ }, label = { Text("Pomoć") })
            }
        }
    }
}

@Composable
private fun MenuButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (pressed) 0.98f else 1f, label = "menu_scale")
    val source = remember { MutableInteractionSource() }

    LaunchedEffect(source) {
        source.interactions.collect { pressed = it is PressInteraction.Press }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .semantics { contentDescription = label },
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        tonalElevation = 2.dp,
        color = MaterialTheme.colorScheme.surfaceVariant,
        interactionSource = source
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text(label, style = MaterialTheme.typography.titleMedium)
        }
    }
}
@Preview(showBackground = true, showSystemUi = true, name = "Home – Light")
@Composable
fun HomeScreenPreview() {
    ReffHelpTheme {
        HomeScreen(
            onNewMatch = {},
            onMyMatches = {},
            onFinance = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Home – Dark")
@Composable
fun HomeScreenPreviewDark() {
    ReffHelpTheme(darkTheme = true) {
        HomeScreen(
            onNewMatch = {},
            onMyMatches = {},
            onFinance = {}
        )
    }
}