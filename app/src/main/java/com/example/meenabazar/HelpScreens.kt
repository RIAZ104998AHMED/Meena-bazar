package com.example.meenabazar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp

private data class HelpQuestion(val question: String, val answer: String)

@Composable
fun HelpScreen() {
    val questions = listOf(
        HelpQuestion("How do I save a product?", "Tap the heart on a product card. Saved styles are collected on the Saved tab so you can return to them later."),
        HelpQuestion("Is this a real checkout?", "No. This course project is an offline demo. It does not collect payment details, contact a store, or schedule a delivery."),
        HelpQuestion("Where are my orders stored?", "Accounts, bags and demo orders are stored locally on this device. Clearing app data or uninstalling the app removes them."),
        HelpQuestion("Can I change my delivery address?", "Each demo order keeps the delivery details entered during checkout. Start a new order to enter a different address."),
        HelpQuestion("How do I get back to shopping?", "Use the Back button at the top or tap Explore in the bottom navigation to return to the collection.")
    )
    var expanded by remember { mutableStateOf<Int?>(0) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text("How can we help?", style = MaterialTheme.typography.headlineLarge, fontFamily = FontFamily.Serif)
        Text("A few quick answers for your everyday shopping experience.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.large) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("NEED A HAND", style = MaterialTheme.typography.labelMedium, letterSpacing = 2.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                Text("Everything in this app is designed to work offline on your device.", color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
        questions.forEachIndexed { index, item ->
            Card(onClick = { expanded = if (expanded == index) null else index }, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(item.question, Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                        Text(if (expanded == index) "−" else "+", style = MaterialTheme.typography.titleLarge)
                    }
                    if (expanded == index) Text(item.answer, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        HorizontalDivider()
        Text("Meena Bazar · Course project", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
