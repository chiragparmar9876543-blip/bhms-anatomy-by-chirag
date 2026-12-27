package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.CollectionsBookmark
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AnatomyViewModel
import com.example.ui.MainTab
import com.example.ui.components.AboutCopyrightDialog
import com.example.ui.screens.AtlasHomeScreen
import com.example.ui.screens.DiagramViewerScreen
import com.example.ui.screens.DiagramsGalleryScreen
import com.example.ui.screens.NoteDetailScreen
import com.example.ui.screens.NotesListScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.BhmsAnatomyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BhmsAnatomyTheme {
                BhmsAnatomyApp()
            }
        }
    }
}

@Composable
fun BhmsAnatomyApp(vm: AnatomyViewModel = viewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val inDetailOrQuiz = state.openNote != null || state.openDiagram != null || state.activeQuiz != null

    if (state.showAboutDialog) {
        AboutCopyrightDialog(onDismiss = { vm.setAboutDialogVisible(false) })
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            if (!inDetailOrQuiz) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 2.dp
                ) {
                    MainTab.entries.forEach { tab ->
                        val selected = state.selectedTab == tab
                        val icon = when (tab) {
                            MainTab.ATLAS -> if (selected) Icons.Filled.Explore else Icons.Outlined.Explore
                            MainTab.NOTES -> if (selected) Icons.Filled.MenuBook else Icons.Outlined.MenuBook
                            MainTab.DIAGRAMS -> if (selected) Icons.Filled.CollectionsBookmark else Icons.Outlined.CollectionsBookmark
                            MainTab.QUIZ -> if (selected) Icons.Filled.Quiz else Icons.Outlined.Quiz
                        }
                        NavigationBarItem(
                            selected = selected,
                            onClick = { vm.selectTab(tab) },
                            icon = { Icon(imageVector = icon, contentDescription = tab.label) },
                            label = { Text(text = tab.label, style = MaterialTheme.typography.labelMedium) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.testTag("nav_tab_${tab.route}")
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            val contentModifier = Modifier.widthIn(max = 720.dp)

            when {
                state.openNote != null -> {
                    val note = state.openNote!!
                    val prog = state.noteProgress[note.id]
                    NoteDetailScreen(
                        note = note,
                        isBookmarked = prog?.isBookmarked == true,
                        isRevised = prog?.isRevised == true,
                        onBack = vm::closeNote,
                        onToggleBookmark = { vm.toggleBookmark(note.id) },
                        onToggleRevised = { vm.toggleRevised(note.id) },
                        onOpenLinkedDiagram = vm::openDiagram,
                        onCopyrightClick = { vm.setAboutDialogVisible(true) },
                        modifier = contentModifier
                    )
                }

                state.openDiagram != null -> {
                    val diagram = state.openDiagram!!
                    DiagramViewerScreen(
                        diagram = diagram,
                        selectedHotspotNumber = state.selectedHotspotNumber,
                        showHotspots = state.showHotspots,
                        onBack = vm::closeDiagram,
                        onSelectHotspot = vm::selectHotspot,
                        onToggleHotspots = vm::toggleShowHotspots,
                        onOpenLinkedNote = vm::openNote,
                        onCopyrightClick = { vm.setAboutDialogVisible(true) },
                        modifier = contentModifier
                    )
                }

                state.selectedTab == MainTab.ATLAS -> {
                    AtlasHomeScreen(
                        state = state,
                        onSearchChange = vm::updateSearchQuery,
                        onOpenRegion = vm::openRegionNotes,
                        onOpenNote = vm::openNote,
                        onOpenDiagram = vm::openDiagram,
                        onStartQuickQuiz = { vm.startQuiz(regionOverride = null, customLength = 10) },
                        onPracticeMissed = vm::startMissedQuestionsQuiz,
                        onSeeAllDiagrams = { vm.selectTab(MainTab.DIAGRAMS) },
                        onCopyrightClick = { vm.setAboutDialogVisible(true) },
                        modifier = contentModifier
                    )
                }

                state.selectedTab == MainTab.NOTES -> {
                    NotesListScreen(
                        state = state,
                        onPaperFilterChange = vm::setNotesPaperFilter,
                        onRegionFilterChange = vm::setNotesRegionFilter,
                        onToggleSavedOnly = vm::toggleNotesSavedOnly,
                        onOpenNote = vm::openNote,
                        onToggleBookmark = vm::toggleBookmark,
                        onCopyrightClick = { vm.setAboutDialogVisible(true) },
                        modifier = contentModifier
                    )
                }

                state.selectedTab == MainTab.DIAGRAMS -> {
                    DiagramsGalleryScreen(
                        state = state,
                        onRegionFilterChange = vm::setDiagramsRegionFilter,
                        onOpenDiagram = vm::openDiagram,
                        onCopyrightClick = { vm.setAboutDialogVisible(true) },
                        modifier = contentModifier
                    )
                }

                state.selectedTab == MainTab.QUIZ -> {
                    QuizScreen(
                        state = state,
                        onSelectRegion = vm::setQuizRegionFilter,
                        onSelectLength = vm::setQuizLength,
                        onStartQuiz = { vm.startQuiz() },
                        onStartMissedQuiz = vm::startMissedQuestionsQuiz,
                        onAnswerOption = vm::answerCurrentQuestion,
                        onNextQuestion = vm::advanceQuiz,
                        onRetryWrong = vm::retryWrongFromCurrentQuiz,
                        onExitQuiz = vm::exitQuiz,
                        onCopyrightClick = { vm.setAboutDialogVisible(true) },
                        modifier = contentModifier
                    )
                }
            }
        }
    }
}
