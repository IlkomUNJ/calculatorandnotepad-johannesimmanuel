package com.example.lectureapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class NotepadUiState(
    val currentEditorText: String = "",
    val savedNoteTitle: String? = null,
    val savedNoteContent: String? = null,
    val noteSavedEvent: Boolean = false,

    val fontSize: Int = 16,
    val isBold: Boolean = false,
    val isItalic: Boolean = false
)

class NotepadViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(NotepadUiState())
    val uiState = _uiState.asStateFlow()

    fun saveNote() {
        val text = _uiState.value.currentEditorText
        if (text.isBlank()) {
            _uiState.update { it.copy(noteSavedEvent = true) }
            return
        }

        val title = text.lines().firstOrNull { it.isNotBlank() } ?: "Tanpa Judul"
        val content = text

        _uiState.update { it.copy(
            savedNoteTitle = title,
            savedNoteContent = content,
            currentEditorText = "",
            noteSavedEvent = true
        )}
    }

    fun onDoneSaving() {
        _uiState.update { it.copy(noteSavedEvent = false) }
    }

    fun startNewNote() {
        _uiState.update { it.copy(
            currentEditorText = ""
        )}
    }

    fun startEditNote() {
        _uiState.update { it.copy(
            currentEditorText = it.savedNoteContent ?: ""
        )}
    }

    fun clearEditor() {
        _uiState.update { it.copy(currentEditorText = "") }
    }

    fun onTextChange(newText: String) {
        _uiState.update { it.copy(currentEditorText = newText) }
    }

    fun toggleBold() {
        _uiState.update { it.copy(isBold = !it.isBold) }
    }

    fun toggleItalic() {
        _uiState.update { it.copy(isItalic = !it.isItalic) }
    }

    fun increaseFontSize() {
        _uiState.update { it.copy(fontSize = it.fontSize + 2) }
    }

    fun decreaseFontSize() {
        _uiState.update { it.copy(fontSize = (it.fontSize - 2).coerceAtLeast(8)) }
    }
}