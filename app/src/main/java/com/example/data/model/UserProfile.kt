package com.example.data.model

import androidx.compose.ui.graphics.Color

data class UserProfile(
    val id: String,
    val name: String,
    val avatarColor: Color,
    val avatarEmoji: String
)

object MockProfiles {
    val list = listOf(
        UserProfile(id = "fan", name = "NetFlix Fan", avatarColor = Color(0xFFE50914), avatarEmoji = "🍿"),
        UserProfile(id = "kids", name = "Kids Zone", avatarColor = Color(0xFFFF9800), avatarEmoji = "🦄"),
        UserProfile(id = "action", name = "Action Hero", avatarColor = Color(0xFF4CAF50), avatarEmoji = "🕵️‍♂️"),
        UserProfile(id = "chill", name = "Chill Out", avatarColor = Color(0xFF00BCD4), avatarEmoji = "🎧")
    )
}
