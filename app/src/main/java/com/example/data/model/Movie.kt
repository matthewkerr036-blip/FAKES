package com.example.data.model

data class Movie(
    val id: String,
    val title: String,
    val description: String,
    val year: Int,
    val maturityRating: String, // e.g. "TV-MA", "PG-13", "PG"
    val duration: String, // e.g. "2h 10m" or "8 Episodes"
    val genre: String, // e.g. "Sci-Fi", "Action", "Drama"
    val backdropUrl: String,
    val posterUrl: String,
    val videoUrl: String,
    val cast: String,
    val rating: Double,
    val isTrending: Boolean = false,
    val isPopular: Boolean = false,
    val isOriginal: Boolean = false,
    val matchPercentage: Int = (85..99).random()
)

object MockMovieData {
    val movies = listOf(
        Movie(
            id = "cosmic_voyage",
            title = "The Cosmic Voyage",
            description = "A team of daring astronauts embark on an interstellar journey through a newly discovered wormhole, testing the limits of human endurance and love across space-time.",
            year = 2024,
            maturityRating = "PG-13",
            duration = "2h 49m",
            genre = "Sci-Fi",
            backdropUrl = "https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1462331940025-496dfbfc7564?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
            cast = "Matthew McConaughey, Anne Hathaway, Jessica Chastain",
            rating = 4.9,
            isTrending = true,
            isOriginal = true
        ),
        Movie(
            id = "cyberpunk_shadows",
            title = "Neon Shadows: Cyberpunk 2099",
            description = "In a rain-slicked, neon-drenched metropolis, a rogue organic detective uncovers a corporate conspiracy to replace consciousness with systemic artificial code.",
            year = 2025,
            maturityRating = "TV-MA",
            duration = "2h 15m",
            genre = "Action",
            backdropUrl = "https://images.unsplash.com/photo-1515621061946-eff1c2a352bd?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1542838132-92c53300491e?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
            cast = "Ryan Gosling, Harrison Ford, Ana de Armas",
            rating = 4.7,
            isTrending = true,
            isPopular = true
        ),
        Movie(
            id = "darkwood",
            title = "Shadow Over Darkwood",
            description = "When a famous podcaster goes missing in the remote woods of Maine, search groups discover symbols of an ancient cult that isn't finished with their sacrifices.",
            year = 2023,
            maturityRating = "TV-MA",
            duration = "1h 48m",
            genre = "Suspense",
            backdropUrl = "https://images.unsplash.com/photo-1509114397022-ed747cca3f65?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1502082553048-f009c37129b9?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4",
            cast = "Vera Farmiga, Patrick Wilson, Lili Taylor",
            rating = 4.4,
            isPopular = true
        ),
        Movie(
            id = "apex_velocity",
            title = "Apex Velocity",
            description = "An ex-Formula 1 speedster is blackmailed into driving the getaway car for the biggest heist of sovereign reserves in European history.",
            year = 2026,
            maturityRating = "PG-13",
            duration = "1h 56m",
            genre = "Action",
            backdropUrl = "https://images.unsplash.com/photo-1568605117036-5fe5e7bab0b7?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1617814076367-b759c7d7e738?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            cast = "Jason Statham, Vin Diesel, Michelle Rodriguez",
            rating = 4.5,
            isTrending = true
        ),
        Movie(
            id = "paris_love",
            title = "Love in Paris Redux",
            description = "An American art restorer meets a mysterious French novelist under the glass pyramid of the Louvre, sparking a decade-spanning romance of missed connections.",
            year = 2024,
            maturityRating = "PG",
            duration = "2h 02m",
            genre = "Drama",
            backdropUrl = "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
            cast = "Timothée Chalamet, Saoirse Ronan, Emma Watson",
            rating = 4.6,
            isPopular = true
        ),
        Movie(
            id = "eldoria",
            title = "Chronicles of Eldoria",
            description = "In a mythical kingdom divided by crystal wars, a young blacksmith's apprentice discovers they are the sole heir to the throne of dragons.",
            year = 2025,
            maturityRating = "PG-13",
            duration = "10 Episodes",
            genre = "Fantasy",
            backdropUrl = "https://images.unsplash.com/photo-1344447677768-be436bb09401?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1534447677768-be436bb09401?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
            cast = "Kit Harington, Emilia Clarke, Peter Dinklage",
            rating = 4.8,
            isOriginal = true,
            isPopular = true
        ),
        Movie(
            id = "silent_deep",
            title = "The Silent Deep",
            description = "Broadcasting from 10,000 meters beneath the Pacific, filmmakers capture bioluminescent leviathans that have never before witnessed sunlight.",
            year = 2022,
            maturityRating = "G",
            duration = "1h 32m",
            genre = "Documentary",
            backdropUrl = "https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1682687220063-4742bd7fd538?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
            cast = "David Attenborough, Sigourney Weaver",
            rating = 4.9,
            isPopular = true
        ),
        Movie(
            id = "culinary_battles",
            title = "Culinary Battles: Global",
            description = "Twelve elite masterchefs representing twelve world cuisines compete in speed-cooking challenges in high-intensity locations.",
            year = 2025,
            maturityRating = "PG",
            duration = "8 Episodes",
            genre = "Reality TV",
            backdropUrl = "https://images.unsplash.com/photo-1555396273-367ea4eb4db5?w=1000&auto=format&fit=crop&q=80",
            posterUrl = "https://images.unsplash.com/photo-1556910103-1c02745aae4d?w=500&auto=format&fit=crop&q=80",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4",
            cast = "Gordon Ramsay, Marcus Samuelsson",
            rating = 4.3,
            isTrending = true
        )
    )

    fun getMovieById(id: String): Movie? {
        return movies.find { it.id == id }
    }
}
