package com.course.android.week8

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * WEEK 8: MVVM - ViewModel Layer
 *
 * The ViewModel:
 * - Holds UI state using LiveData
 * - Contains business logic (validation here)
 * - Talks to the Repository to get/save data
 * - DOES NOT directly reference the Activity/Fragment
 */
class UserViewModel : ViewModel() {

    // Repository is created here (in real apps: inject it)
    private val repository = UserRepository()

    // LiveData for the user profile display text
    private val _userDisplay = MutableLiveData<String>("No user saved yet.")
    val userDisplay: LiveData<String> = _userDisplay

    // LiveData for error messages
    private val _errorMessage = MutableLiveData<String>("")
    val errorMessage: LiveData<String> = _errorMessage

    /**
     * Save a user after validating input.
     * The View calls this method; the ViewModel handles logic.
     */
    fun saveUser(firstName: String, lastName: String, ageText: String) {
        // Validation (business logic stays in ViewModel, not View!)
        if (firstName.isBlank() || lastName.isBlank()) {
            _errorMessage.value = "Please enter first and last name."
            return
        }

        val age = ageText.toIntOrNull()
        if (age == null || age <= 0) {
            _errorMessage.value = "Please enter a valid age."
            return
        }

        // Create model and save via repository
        val user = User(firstName.trim(), lastName.trim(), age)
        repository.saveUser(user)

        // Update LiveData → View will auto-update
        _userDisplay.value = "Name: ${user.fullName}\nAge: ${user.age}"
        _errorMessage.value = ""
    }
}
