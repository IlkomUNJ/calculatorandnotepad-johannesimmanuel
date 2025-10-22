package com.example.lectureapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotepadEditorScreen(
    viewModel: NotepadViewModel,
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val clipboardManager = LocalClipboardManager.current
    var showStyleMenu by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.noteSavedEvent) {
        if (uiState.noteSavedEvent) {
            viewModel.onDoneSaving()
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Note") },
                actions = {
                    IconButton(onClick = { viewModel.saveNote() }) {
                        Text("Save", fontSize = 12.sp, maxLines = 1)
                    }

                    IconButton(onClick = { viewModel.clearEditor() }) {
                        Text("Clear", fontSize = 12.sp, maxLines = 1)
                    }
                    IconButton(onClick = {
                        clipboardManager.setText(AnnotatedString(uiState.currentEditorText))
                    }) {
                        Text("Copy", fontSize = 12.sp, maxLines = 1)
                    }
                    IconButton(onClick = {
                        clipboardManager.getText()?.let {
                            viewModel.onTextChange(uiState.currentEditorText + it.text)
                        }
                    }) {
                        Text("Paste", fontSize = 12.sp, maxLines = 1)
                    }
                    IconButton(onClick = {
                        clipboardManager.setText(AnnotatedString(uiState.currentEditorText))
                        viewModel.onTextChange("")
                    }) {
                        Text("Cut", fontSize = 12.sp, maxLines = 1)
                    }

                    Box {
                        IconButton(onClick = { showStyleMenu = true }) {
                            Text("Style", fontSize = 12.sp, maxLines = 1)
                        }
                        DropdownMenu(
                            expanded = showStyleMenu,
                            onDismissRequest = { showStyleMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Bold") },
                                onClick = { viewModel.toggleBold(); showStyleMenu = false },
                                leadingIcon = { Text("B", fontWeight = FontWeight.Bold) }
                            )
                            DropdownMenuItem(
                                text = { Text("Italic") },
                                onClick = { viewModel.toggleItalic(); showStyleMenu = false },
                                leadingIcon = { Text("I", fontStyle = FontStyle.Italic) }
                            )
                            DropdownMenuItem(
                                text = { Text("Perbesar Teks") },
                                onClick = { viewModel.increaseFontSize(); showStyleMenu = false },
                                leadingIcon = { Text("A+", fontSize = 14.sp) }
                            )
                            DropdownMenuItem(
                                text = { Text("Perkecil Teks") },
                                onClick = { viewModel.decreaseFontSize(); showStyleMenu = false },
                                leadingIcon = { Text("A-", fontSize = 12.sp) }
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        SelectionContainer {
            TextField(
                value = uiState.currentEditorText,
                onValueChange = { viewModel.onTextChange(it) },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                textStyle = TextStyle(
                    fontWeight = if (uiState.isBold) FontWeight.Bold else FontWeight.Normal,
                    fontStyle = if (uiState.isItalic) FontStyle.Italic else FontStyle.Normal,
                    fontSize = uiState.fontSize.sp
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                placeholder = { Text(text = "Mulai menulis...") }
            )
        }
    }
}