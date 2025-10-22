package com.example.lectureapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel) {
    val expression = viewModel.expression.value
    val mainDisplay = viewModel.mainDisplay.value
    val isInverse = viewModel.isInverse.value

    var showScientificDialog by remember { mutableStateOf(false) }

    val buttonLayout = listOf(
        listOf("C", "⌫", "all", "/"),
        listOf("7", "8", "9", "*"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("0", ".", "=")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()), // Scrollable
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom
        ) {

            Text(
                text = expression,
                color = Color.Gray,
                fontSize = 32.sp,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.End,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = mainDisplay,
                color = Color.White,
                fontSize = 64.sp,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.End,
                maxLines = 2
            )
        }

        buttonLayout.forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                row.forEach { symbol ->
                    CalculatorButton(
                        symbol = symbol,
                        modifier = Modifier
                            .weight(if (symbol == "0") 2f else 1f)
                            .aspectRatio(if (symbol == "0") 2.5f else 1.25f), // Tombol tidak terlalu besar
                        onClick = {
                            if (symbol == "all") {
                                showScientificDialog = true
                            } else {
                                viewModel.onButtonPress(symbol)
                            }
                        }
                    )
                }
            }
        }
    }

    if (showScientificDialog) {
        ScientificCalculatorDialog(
            isInverse = isInverse,
            onDismiss = { showScientificDialog = false },
            onButtonPress = { symbol ->
                viewModel.onButtonPress(symbol)
            }
        )
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val (backgroundColor, textColor) = when (symbol) {
        in "0".."9", "." -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        in "C", "⌫" -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        "all" -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.onPrimary
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .padding(4.dp)
            .background(backgroundColor, MaterialTheme.shapes.medium)
            .clickable { onClick() }
    ) {
        Text(
            text = symbol,
            color = textColor,
            fontSize = 32.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ScientificCalculatorDialog(
    isInverse: Boolean,
    onDismiss: () -> Unit,
    onButtonPress: (String) -> Unit
) {
    val scientificButtons = listOf(
        "sin", "cos", "tan", "inv",
        "ln", "log", "sqrt", "x^y",
        "x!", "1/x", "(", ")"
    )

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.padding(16.dp)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(scientificButtons) { symbol ->
                    ScientificButton(
                        symbol = symbol,
                        isInverse = isInverse,
                        onClick = { onButtonPress(symbol) }
                    )
                }
            }
        }
    }
}

@Composable
fun ScientificButton(
    symbol: String,
    isInverse: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isActive = (symbol == "inv" && isInverse)

    val backgroundColor = when {
        isActive -> MaterialTheme.colorScheme.tertiary
        symbol == "inv" -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.primaryContainer
    }

    val textColor = when {
        isActive -> MaterialTheme.colorScheme.onTertiary
        symbol == "inv" -> MaterialTheme.colorScheme.onSecondary
        else -> MaterialTheme.colorScheme.onPrimaryContainer
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .aspectRatio(1.5f)
            .background(backgroundColor, MaterialTheme.shapes.medium)
            .clickable { onClick() }
    ) {
        Text(
            text = symbol,
            color = textColor,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}