package com.example.repository

import com.example.data.local.WatchlistDao
import com.example.data.local.WatchlistEntity
import com.example.data.model.Movie
import com.example.data.model.MockMovieData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MovieRepository(private val watchlistDao: WatchlistDao) {

    fun getMovies(): List<Movie> = MockMovieData.movies

    fun getTrendingMovies(): List<Movie> = MockMovieData.movies.filter { it.isTrending }

    fun getPopularMovies(): List<Movie> = MockMovieData.movies.filter { it.isPopular }

    fun getOriginalMovies(): List<Movie> = MockMovieData.movies.filter { it.isOriginal }

    fun getMoviesByGenre(genre: String): List<Movie> {
        return MockMovieData.movies.filter { it.genre.equals(genre, ignoreCase = true) }
    }

    fun searchMovies(query: String): List<Movie> {
        if (query.isBlank()) return MockMovieData.movies
        return MockMovieData.movies.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.genre.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true) ||
            it.cast.contains(query, ignoreCase = true)
        }
    }

    fun getMovieById(id: String): Movie? = MockMovieData.getMovieById(id)

    fun getWatchlistForProfile(profileId: String): Flow<List<Movie>> {
        return watchlistDao.getWatchlistForProfile(profileId).map { entities ->
            entities.mapNotNull { entity ->
                getMovieById(entity.movieId)
            }
        }
    }

    suspend fun addToWatchlist(profileId: String, movieId: String) {
        watchlistDao.addToWatchlist(WatchlistEntity(movieId = movieId, profileId = profileId))
    }

    suspend fun removeFromWatchlist(profileId: String, movieId: String) {
        watchlistDao.removeFromWatchlist(profileId, movieId)
    }

    fun isMovieInWatchlistFlow(profileId: String, movieId: String): Flow<Boolean> {
        return watchlistDao.isMovieInWatchlistFlow(profileId, movieId)
    }

    suspend fun isMovieInWatchlist(profileId: String, movieId: String): Boolean {
        return watchlistDao.isMovieInWatchlist(profileId, movieId)
    }
}
