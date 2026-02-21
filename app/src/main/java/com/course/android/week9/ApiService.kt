package com.course.android.week9

import retrofit2.http.GET

/**
 * WEEK 9: Networking - API interface
 *
 * Retrofit uses an interface with annotations to define API calls.
 * @GET("posts") means: make a GET request to {baseUrl}/posts
 */
interface ApiService {

    // Returns a list of posts from JSONPlaceholder (free test API)
    @GET("posts")
    suspend fun getPosts(): List<Post>
}
