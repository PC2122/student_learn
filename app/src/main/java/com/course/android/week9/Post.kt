package com.course.android.week9

/**
 * WEEK 9: Model - Post data class
 * Matches the JSON structure from JSONPlaceholder API
 * { "userId": 1, "id": 1, "title": "...", "body": "..." }
 */
data class Post(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)
