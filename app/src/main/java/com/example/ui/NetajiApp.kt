package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.outlined.FolderSpecial
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.AppLanguage
import com.example.ui.components.ArchivalAudioDeck
import com.example.ui.components.LanguageTogglePill
import com.example.ui.screens.ArchiveScreen
import com.example.ui.screens.ChapterReaderScreen
import com.example.ui.screens.CreatorStudioScreen
import com.example.ui.screens.DocumentaryHomeScreen
import com.example.ui.screens.TeleprompterScreen
import com.example.ui.theme.AntiqueBrass
import com.example.ui.theme.ArchivalSlate
import com.example.ui.theme.DeepBronze
import com.example.ui.theme.EditorialDisplayFont
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.WarmGoldHighlight
import com.example.viewmodel.DocumentaryViewModel
import kotlinx.coroutines.launch

private const val ROUTE_DOCUMENTARY = "documentary"
private const val ROUTE_ARCHIVE = "archive"
private const val ROUTE_STUDIO = "creator_studio"
private const val ROUTE_READER_BASE = "chapter_reader"
private const val ROUTE_READER = "chapter_reader/{chapterIndex}"
private const val ROUTE_TELEPROMPTER = "teleprompter"

private data class TopLevelDestination(
    val route: String,
    val labelHindi: String,
    val labelEnglish: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        route = ROUTE_DOCUMENTARY,
        labelHindi = "डॉक्यूमेंट्री",
        labelEnglish = "Documentary",
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook
    ),
    TopLevelDestination(
        route = ROUTE_ARCHIVE,
        labelHindi = "अभिलेखागार",
        labelEnglish = "Archive",
        selectedIcon = Icons.Filled.FolderSpecial,
        unselectedIcon = Icons.Outlined.FolderSpecial
    ),
    TopLevelDestination(
        route = ROUTE_STUDIO,
        labelHindi = "स्टूडियो",
        labelEnglish = "Studio",
        selectedIcon = Icons.Filled.VideoLibrary,
        unselectedIcon = Icons.Outlined.VideoLibrary
    )
)

@Composable
fun NetajiApp(
    viewModel: DocumentaryViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_DOCUMENTARY
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val isTopLevelRoute = topLevelDestinations.any { it.route == currentRoute }
    val isTeleprompterRoute = currentRoute == ROUTE_TELEPROMPTER
    val showAudioDeck = !isTeleprompterRoute

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openChapterReader(chapterIndex: Int) {
        navController.navigate("$ROUTE_READER_BASE/$chapterIndex") {
            launchSingleTop = true
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianCanvas)
    ) {
        val useNavigationRail = maxWidth >= 680.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavigationRail && isTopLevelRoute) {
                NavigationRail(
                    containerColor = ArchivalSlate,
                    modifier = Modifier
                        .fillMaxHeight()
                        .statusBarsPadding()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    Spacer(Modifier.size(16.dp))
                    topLevelDestinations.forEach { dest ->
                        val selected = currentRoute == dest.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(dest.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                    contentDescription = dest.labelEnglish
                                )
                            },
                            label = {
                                Text(
                                    text = if (uiState.language == AppLanguage.HINDI) dest.labelHindi else dest.labelEnglish,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = WarmGoldHighlight,
                                selectedTextColor = WarmGoldHighlight,
                                indicatorColor = DeepBronze,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("nav_rail_${dest.route}")
                        )
                    }
                }
            }

            Scaffold(
                modifier = Modifier.weight(1f),
                containerColor = ObsidianCanvas,
                contentWindowInsets = if (isTeleprompterRoute) WindowInsets(0, 0, 0, 0) else WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    if (isTopLevelRoute) {
                        ArchivalTopBar(
                            language = uiState.language,
                            onSelectLanguage = viewModel::setLanguage
                        )
                    }
                },
                bottomBar = {
                    if (!isTeleprompterRoute) {
                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (showAudioDeck) {
                                ArchivalAudioDeck(
                                    language = uiState.language,
                                    activeChapter = uiState.activeChapter,
                                    narration = uiState.narration,
                                    onPlayPause = viewModel::playOrPause,
                                    onPrevious = viewModel::previousParagraph,
                                    onNext = viewModel::nextParagraph,
                                    onCycleSpeed = viewModel::cycleSpeechRate,
                                    onOpenActiveChapter = {
                                        if (!currentRoute.startsWith(ROUTE_READER_BASE)) {
                                            openChapterReader(uiState.narration.activeChapterIndex)
                                        }
                                    },
                                    onDismissWarning = viewModel::dismissTtsWarning,
                                    modifier = if (useNavigationRail || !isTopLevelRoute) {
                                        Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                                    } else {
                                        Modifier
                                    }
                                )
                            }

                            if (!useNavigationRail && isTopLevelRoute) {
                                NavigationBar(
                                    containerColor = ArchivalSlate,
                                    windowInsets = WindowInsets.navigationBars
                                ) {
                                    topLevelDestinations.forEach { dest ->
                                        val selected = currentRoute == dest.route
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { navigateTopLevel(dest.route) },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                                    contentDescription = dest.labelEnglish
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = if (uiState.language == AppLanguage.HINDI) dest.labelHindi else dest.labelEnglish,
                                                    style = MaterialTheme.typography.labelSmall
                                                )
                                            },
                                            colors = NavigationBarItemDefaults.colors(
                                                selectedIconColor = WarmGoldHighlight,
                                                selectedTextColor = WarmGoldHighlight,
                                                indicatorColor = DeepBronze,
                                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                            ),
                                            modifier = Modifier.testTag("nav_bar_${dest.route}")
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_DOCUMENTARY
                    ) {
                        composable(ROUTE_DOCUMENTARY) {
                            DocumentaryHomeScreen(
                                uiState = uiState,
                                onOpenChapter = { index -> openChapterReader(index) },
                                onPlayDocumentary = { viewModel.playOrPause() },
                                onPlayChapter = { index ->
                                    viewModel.playFrom(index, 0)
                                },
                                onOpenTeleprompter = {
                                    viewModel.pauseNarration()
                                    navController.navigate(ROUTE_TELEPROMPTER)
                                }
                            )
                        }

                        composable(ROUTE_ARCHIVE) {
                            ArchiveScreen(uiState = uiState)
                        }

                        composable(ROUTE_STUDIO) {
                            CreatorStudioScreen(
                                uiState = uiState,
                                onSelectThumbnailPreset = viewModel::selectThumbnailPreset,
                                onOpenTeleprompter = {
                                    viewModel.pauseNarration()
                                    navController.navigate(ROUTE_TELEPROMPTER)
                                },
                                onBuildFormattedScript = { includeCues ->
                                    viewModel.buildFullFormattedScript(includeCues)
                                },
                                onShowMessage = { message ->
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar(message)
                                    }
                                }
                            )
                        }

                        composable(
                            route = ROUTE_READER,
                            arguments = listOf(
                                navArgument("chapterIndex") { type = NavType.IntType }
                            )
                        ) { entry ->
                            val idx = entry.arguments?.getInt("chapterIndex") ?: 0
                            ChapterReaderScreen(
                                chapterIndex = idx,
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onSelectLanguage = viewModel::setLanguage,
                                onToggleDirectorCues = viewModel::toggleDirectorCues,
                                onToggleChapterCompleted = viewModel::toggleChapterCompleted,
                                onPlayParagraph = { chIdx, pIdx ->
                                    viewModel.playFrom(chIdx, pIdx)
                                },
                                onNavigateChapter = { targetIdx ->
                                    val currentChapter = uiState.chapters.getOrNull(idx)
                                    if (currentChapter != null) {
                                        viewModel.markChapterCompleted(currentChapter.id)
                                    }
                                    navController.navigate("$ROUTE_READER_BASE/$targetIdx") {
                                        popUpTo(ROUTE_READER) { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable(ROUTE_TELEPROMPTER) {
                            TeleprompterScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onSelectLanguage = viewModel::setLanguage
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ArchivalTopBar(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(ObsidianCanvas)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "NETAJI • 1945",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = EditorialDisplayFont
                ),
                color = WarmGoldHighlight
            )
            Text(
                text = if (language == AppLanguage.HINDI) {
                    "ऐतिहासिक डॉक्यूमेंट्री एवं क्रिएटर स्टूडियो"
                } else {
                    "Historical Documentary & Creator Studio"
                },
                style = MaterialTheme.typography.labelSmall,
                color = AntiqueBrass.copy(alpha = 0.85f)
            )
        }
        Spacer(Modifier.width(8.dp))
        LanguageTogglePill(
            language = language,
            onSelectLanguage = onSelectLanguage
        )
    }
}
