package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchlistDao {
    @Query("SELECT * FROM watchlist_table WHERE profileId = :profileId ORDER BY addedAt DESC")
    fun getWatchlistForProfile(profileId: String): Flow<List<WatchlistEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToWatchlist(item: WatchlistEntity)

    @Query("DELETE FROM watchlist_table WHERE profileId = :profileId AND movieId = :movieId")
    suspend fun removeFromWatchlist(profileId: String, movieId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM watchlist_table WHERE profileId = :profileId AND movieId = :movieId LIMIT 1)")
    fun isMovieInWatchlistFlow(profileId: String, movieId: String): Flow<Boolean>

    @Query("SELECT EXISTS(SELECT 1 FROM watchlist_table WHERE profileId = :profileId AND movieId = :movieId LIMIT 1)")
    suspend fun isMovieInWatchlist(profileId: String, movieId: String): Boolean
}
