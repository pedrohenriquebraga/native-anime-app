package com.flowapps.tsukiplay.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.flowapps.tsukiplay.components.HeaderComponent
import com.flowapps.tsukiplay.data.models.FavoriteItem
import com.flowapps.tsukiplay.data.views.AnimeDetailsState
import com.flowapps.tsukiplay.data.views.AnimeViewModel
import com.flowapps.tsukiplay.data.views.FavoritesViewModel
import com.flowapps.tsukiplay.data.views.SettingsViewModel
import com.flowapps.tsukiplay.screens.AnimeDetailsScreen
import com.flowapps.tsukiplay.screens.ExplorerScreen
import com.flowapps.tsukiplay.screens.FavoritesScreen
import com.flowapps.tsukiplay.screens.HomeScreen
import com.flowapps.tsukiplay.screens.SettingsScreen

data class BottomTab(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val bottomTabs = listOf(
    BottomTab("home", "Início", Icons.Default.Home),
    BottomTab("explorer", "Explorar", Icons.Default.Explore),
    BottomTab("favorites", "Favoritos", Icons.Default.Favorite),
    BottomTab("settings", "Ajustes", Icons.Default.Settings)
)

@Composable
fun AppNavigation(
    animeViewModel: AnimeViewModel = viewModel()
) {
    val uiState by animeViewModel.uiState.collectAsState()
    val favoritesViewModel: FavoritesViewModel = viewModel()
    val favorites by favoritesViewModel.favoritesState.collectAsState()

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val isDetailsRoute = currentRoute?.startsWith("details/") == true

    val showBottomBar = currentRoute in bottomTabs.map { it.route }
    var detailTitle by remember { mutableStateOf("Detalhes") }

    Scaffold(
        topBar = {
            val title = when (currentRoute) {
                "home" -> "Bem-vindo"
                "favorites" -> "Favoritos"
                "explorer" -> "Explorar"
                "settings" -> "Ajustes"
                else -> {
                    if (isDetailsRoute) detailTitle else ""
                }
            }
            HeaderComponent(title = title, onBack = {
                navController.popBackStack()
            }, showBack = !showBottomBar, isTransparent = isDetailsRoute)
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    modifier = Modifier.background(MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    bottomTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(tab.icon, contentDescription = tab.route)
                            },
                            label = { Text(text = tab.label) },
                            colors = NavigationBarItemColors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                selectedIndicatorColor = MaterialTheme.colorScheme.primary.copy(
                                    alpha = 0.5f
                                ),
                                unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                                disabledIconColor = Color.Gray,
                                disabledTextColor = Color.Gray
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(
                top = if (isDetailsRoute) 0.dp else innerPadding.calculateTopPadding(),
                bottom = innerPadding.calculateBottomPadding()
            )
        ) {
            composable("home") {
                HomeScreen(onAnimePress = { id ->
                    navController.navigate("details/$id") {
                        restoreState = true
                    }
                }, uiState = uiState, onRetry = {
                    animeViewModel.loadHomeData()
                })
            }

            composable("explorer") {
                val explorerState by animeViewModel.explorerState.collectAsState()
                val searchState by animeViewModel.searchState.collectAsState()

                ExplorerScreen(
                    explorerState = explorerState,
                    searchState = searchState,
                    onAnimePress = { id ->
                        navController.navigate("details/$id")
                    },
                    onSearch = { query, genre -> animeViewModel.searchAnime(query, genre) },
                    onClearSearch = { animeViewModel.clearSearch() },
                    onLoadExplorer = {
                        animeViewModel.loadExplorer()
                    }
                )
            }

            composable("favorites") {
                FavoritesScreen(
                    favorites = favorites,
                    onAnimePress = { id ->
                        navController.navigate("details/$id") {
                            restoreState = true
                        }
                    }
                )
            }

            composable("settings") {
                val settingsViewModel: SettingsViewModel = viewModel()
                val settings by settingsViewModel.settingsState.collectAsState()

                SettingsScreen(
                    settings = settings,
                    onUpdateSetting = { newSettings ->
                        settingsViewModel.updateSettings(newSettings)
                    }
                )
            }

            composable(
                route = "details/{animeId}",
                arguments = listOf(navArgument("animeId") { type = NavType.IntType })
            ) { backEntry ->
                val animeId = backEntry.arguments?.getInt("animeId") ?: return@composable
                val detailsState by animeViewModel.detailState.collectAsState()
                val isFavorite = favorites.data.any { it.id == animeId }

                AnimeDetailsScreen(
                    onLoadDetails = { it -> animeViewModel.loadAnimeDetails(it) },
                    detailsState = detailsState,
                    animeId = animeId,
                    onTitleChange = { it -> detailTitle = it },
                    isFavorite = isFavorite,
                    onToggleFavorite = {
                        if (detailsState is AnimeDetailsState.Success) {
                            val anime = (detailsState as AnimeDetailsState.Success).details
                            val favoriteItem = FavoriteItem(
                                id = anime.id,
                                title = anime.titleEnglish ?: anime.title,
                                episodes = anime.episodes,
                                year = anime.year,
                                imageUrl = anime.images.jpg.largeImageUrl
                            )
                            favoritesViewModel.toggleFavorite(favoriteItem)
                        }
                    }
                )
            }
        }
    }
}
