package com.course.android.week8

/**
 * WEEK 8: MVVM - Repository Layer
 *
 * The Repository is the single source of truth for data.
 * It abstracts where data comes from (network, database, cache).
 * The ViewModel talks to the Repository, never directly to the data source.
 *
 * In a real app, this would call an API or database.
 * Here we keep it simple — it just stores one user in memory.
 */
class UserRepository {

    // In-memory storage for simplicity (no database/network yet)
    private var currentUser: User? = null

    // Save a user (in a real app: save to Room DB or send to API)
    fun saveUser(user: User) {
        currentUser = user
    }

    // Get the saved user
    fun getUser(): User? {
        return currentUser
    }
}
