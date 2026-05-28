package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.Movie
import com.example.data.model.UserProfile
import com.example.repository.MovieRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = MovieRepository(database.watchlistDao())

    // Profile State
    private val _selectedProfile = MutableStateFlow<UserProfile?>(null)
    val selectedProfile: StateFlow<UserProfile?> = _selectedProfile.asStateFlow()

    // Movie Lists
    val trendingMovies = repository.getTrendingMovies()
    val popularMovies = repository.getPopularMovies()
    val originalMovies = repository.getOriginalMovies()

    // Watchlist state linked reactively to selected profile
    val watchlist: StateFlow<List<Movie>> = _selectedProfile
        .flatMapLatest { profile ->
            if (profile == null) {
                flowOf(emptyList())
            } else {
                repository.getWatchlistForProfile(profile.id)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Search query and results
    val searchQuery = MutableStateFlow("")
    val searchResults: StateFlow<List<Movie>> = searchQuery
        .debounce(150)
        .map { query ->
            repository.searchMovies(query)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = repository.getMovies()
        )

    // Selected Movie (for Detailed View panel)
    private val _selectedMovie = MutableStateFlow<Movie?>(null)
    val selectedMovie: StateFlow<Movie?> = _selectedMovie.asStateFlow()

    // Interactive Full-screen Stream Movie
    private val _streamingMovie = MutableStateFlow<Movie?>(null)
    val streamingMovie: StateFlow<Movie?> = _streamingMovie.asStateFlow()

    fun selectProfile(profile: UserProfile?) {
        _selectedProfile.value = profile
    }

    fun selectMovie(movie: Movie?) {
        _selectedMovie.value = movie
    }

    fun setStreamingMovie(movie: Movie?) {
        _streamingMovie.value = movie
    }

    fun toggleWatchlist(movieId: String) {
        val profile = _selectedProfile.value ?: return
        viewModelScope.launch {
            val exists = repository.isMovieInWatchlist(profile.id, movieId)
            if (exists) {
                repository.removeFromWatchlist(profile.id, movieId)
            } else {
                repository.addToWatchlist(profile.id, movieId)
            }
        }
    }

    fun isMovieInWatchlistFlow(movieId: String): Flow<Boolean> {
        val profile = _selectedProfile.value ?: return flowOf(false)
        return repository.isMovieInWatchlistFlow(profile.id, movieId)
    }

    fun searchMovies(query: String) {
        searchQuery.value = query
    }
}
