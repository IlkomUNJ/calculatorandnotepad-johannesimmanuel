package com.example.lectureapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

enum class Screen {
    MENU,
    CALCULATOR,
    NOTEPAD_LIST,
    NOTEPAD_EDITOR
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val notepadViewModel: NotepadViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.MENU.name
    ) {
        composable(Screen.MENU.name) {
            MenuScreen(
                onCalculatorClick = {
                    navController.navigate(Screen.CALCULATOR.name)
                },
                onNotepadClick = {
                    navController.navigate(Screen.NOTEPAD_LIST.name)
                }
            )
        }

        composable(Screen.CALCULATOR.name) {
            val calculatorViewModel: CalculatorViewModel = viewModel()
            CalculatorScreen(viewModel = calculatorViewModel)
        }

        composable(Screen.NOTEPAD_LIST.name) {
            NotepadListScreen(
                viewModel = notepadViewModel,
                onAddNewNoteClick = {
                    notepadViewModel.startNewNote()
                    navController.navigate(Screen.NOTEPAD_EDITOR.name)
                },
                onEditNoteClick = {
                    notepadViewModel.startEditNote()
                    navController.navigate(Screen.NOTEPAD_EDITOR.name)
                }
            )
        }

        composable(Screen.NOTEPAD_EDITOR.name) {
            NotepadEditorScreen(
                viewModel = notepadViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}