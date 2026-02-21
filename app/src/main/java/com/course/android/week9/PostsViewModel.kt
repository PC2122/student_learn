package com.course.android.week9

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * WEEK 9: Networking ViewModel
 *
 * Uses Retrofit + Coroutines to fetch data from a real API.
 * API: https://jsonplaceholder.typicode.com/posts (free test API)
 *
 * Key concepts:
 * - Retrofit: HTTP client library for Android
 * - Coroutines: way to do async work without blocking the UI
 * - viewModelScope: coroutine scope tied to ViewModel lifecycle
 */
class PostsViewModel : ViewModel() {

    // Create Retrofit instance (only once — ideally in a singleton)
    private val api: ApiService = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)

    private val _posts = MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> = _posts

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>("")
    val errorMessage: LiveData<String> = _errorMessage

    /**
     * Fetch posts from the API.
     * viewModelScope ensures the coroutine is cancelled when ViewModel is cleared.
     */
    fun fetchPosts() {
        _isLoading.value = true
        _errorMessage.value = ""

        // Launch a coroutine in the background
        viewModelScope.launch {
            try {
                // 'suspend' function — waits for result without blocking the main thread
                val result = api.getPosts()

                // Show only first 10 posts for simplicity
                _posts.value = result.take(10)

            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
