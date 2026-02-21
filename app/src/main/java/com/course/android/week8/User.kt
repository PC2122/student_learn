package com.course.android.week8

/**
 * WEEK 8: MVVM - Model Layer
 *
 * A Model is just a data class that holds data.
 * In Kotlin, 'data class' automatically generates equals(), hashCode(), toString()
 */
data class User(
    val firstName: String,
    val lastName: String,
    val age: Int
) {
    // A computed property (no extra storage needed)
    val fullName: String
        get() = "$firstName $lastName"
}
