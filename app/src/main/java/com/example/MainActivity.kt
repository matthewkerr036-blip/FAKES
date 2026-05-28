package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.Movie
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.NetflixDarkBackground
import com.example.ui.theme.NetflixLightBlack
import com.example.ui.theme.NetflixRed
import com.example.ui.viewmodel.MovieViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainContainer()
            }
        }
    }
}

enum class NavigationRoutes(val route: String, val label: String, val iconFilled: ImageVector, val iconOutlined: ImageVector) {
    HOME("home", "Home", Icons.Filled.Home, Icons.Outlined.Home),
    SEARCH("search", "Search", Icons.Filled.Search, Icons.Outlined.Search),
    MY_LIST("mylist", "My List", Icons.Filled.VideoLibrary, Icons.Outlined.VideoLibrary)
}

@Composable
fun MainContainer() {
    val viewModel: MovieViewModel = viewModel()
    val selectedProfile by viewModel.selectedProfile.collectAsStateWithLifecycle()
    val streamingMovie by viewModel.streamingMovie.collectAsStateWithLifecycle()
    val selectedMovie by viewModel.selectedMovie.collectAsStateWithLifecycle()
    val watchlistMovies by viewModel.watchlist.collectAsStateWithLifecycle()

    // Screen States
    var currentRoute by remember { mutableStateOf(NavigationRoutes.HOME.route) }

    // 1. If currently streaming a movie, render the full-screen cinematic video player immediately
    if (streamingMovie != null) {
        PlayerScreen(
            movie = streamingMovie!!,
            onBackClick = { viewModel.setStreamingMovie(null) }
        )
        return
    }

    // 2. If no profile has been chosen yet, display profile choice screen
    if (selectedProfile == null) {
        ProfileScreen(
            onProfileSelected = { profile ->
                viewModel.selectProfile(profile)
                currentRoute = NavigationRoutes.HOME.route
            }
        )
        return
    }

    // 3. Main scaffold shell containing Home, Search, My List viewports
    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = NetflixDarkBackground,
                tonalElevation = 8.dp,
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("app_navigation_bar")
            ) {
                NavigationRoutes.entries.forEach { navItem ->
                    val isSelected = currentRoute == navItem.route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            viewModel.selectMovie(null) // auto-close panels when navigating tabs
                            currentRoute = navItem.route
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) navItem.iconFilled else navItem.iconOutlined,
                                contentDescription = navItem.label,
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        label = {
                            Text(
                                text = navItem.label,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = NetflixRed,
                            selectedTextColor = NetflixRed,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color.Transparent
                        ),
                        modifier = Modifier.testTag("nav_tab_${navItem.route}")
                    )
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(NetflixDarkBackground)
                .padding(innerPadding)
        ) {
            // Main views viewport
            when (currentRoute) {
                NavigationRoutes.HOME.route -> {
                    val trending by remember { derivedStateOf { viewModel.trendingMovies } }
                    val popular by remember { derivedStateOf { viewModel.popularMovies } }
                    val originals by remember { derivedStateOf { viewModel.originalMovies } }
                    val watchlistIds = remember(watchlistMovies) { watchlistMovies.map { it.id }.toSet() }

                    HomeScreen(
                        trendingMovies = trending,
                        popularMovies = popular,
                        originalMovies = originals,
                        watchlistIds = watchlistIds,
                        onMovieClick = { viewModel.selectMovie(it) },
                        onPlayMovie = { viewModel.setStreamingMovie(it) },
                        onWatchlistToggle = { viewModel.toggleWatchlist(it.id) }
                    )
                }

                NavigationRoutes.SEARCH.route -> {
                    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
                    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()

                    SearchScreen(
                        searchQuery = searchQuery,
                        searchResults = searchResults,
                        onQueryChange = { viewModel.searchMovies(it) },
                        onMovieClick = { viewModel.selectMovie(it) },
                        onPlayMovie = { viewModel.setStreamingMovie(it) }
                    )
                }

                NavigationRoutes.MY_LIST.route -> {
                    WatchlistScreen(
                        watchlistMovies = watchlistMovies,
                        onMovieClick = { viewModel.selectMovie(it) },
                        onNavigateHome = { currentRoute = NavigationRoutes.HOME.route }
                    )
                }
            }

            // High-fidelity Floating switch profile badge in top-right corner (except on details)
            if (selectedMovie == null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 48.dp, end = 16.dp)
                        .size(36.dp)
                        .background(selectedProfile!!.avatarColor, shape = CircleShape)
                        .clickable { viewModel.selectProfile(null) }
                        .testTag("toolbar_profile_switcher"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = selectedProfile!!.avatarEmoji,
                        fontSize = 18.sp
                    )
                }
            }

            // 4. Overlaid cinematic Detail Panel drawer
            if (selectedMovie != null) {
                val isInWatchlist = watchlistMovies.any { it.id == selectedMovie!!.id }
                DetailsScreen(
                    movie = selectedMovie!!,
                    isInWatchlist = isInWatchlist,
                    onBackClick = { viewModel.selectMovie(null) },
                    onPlayClick = {
                        val toPlay = selectedMovie!!
                        viewModel.selectMovie(null) // clear details
                        viewModel.setStreamingMovie(toPlay)
                    },
                    onWatchlistToggle = { viewModel.toggleWatchlist(selectedMovie!!.id) },
                    onSimilarMovieClick = { viewModel.selectMovie(it) }
                )
            }
        }
    }
}
