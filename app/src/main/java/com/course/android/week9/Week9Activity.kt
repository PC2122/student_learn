package com.course.android.week9

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek9Binding

/**
 * WEEK 9: Networking with Retrofit
 *
 * Steps:
 * 1. Add INTERNET permission in AndroidManifest.xml ✅ (already done)
 * 2. Create a Retrofit API interface (ApiService.kt)
 * 3. Create a data class matching the JSON response (Post.kt)
 * 4. Use a ViewModel + coroutines to fetch data (PostsViewModel.kt)
 * 5. Observe LiveData and display results here
 */
class Week9Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek9Binding
    private val viewModel: PostsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek9Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 9 - Networking"

        // Observe loading state
        viewModel.isLoading.observe(this) { loading ->
            binding.tvLoading.text = if (loading) "Loading... ⏳" else ""
            binding.btnFetchPosts.isEnabled = !loading
        }

        // Observe posts and display them
        viewModel.posts.observe(this) { posts ->
            if (posts.isEmpty()) return@observe
            val text = posts.joinToString("\n\n") { post ->
                "📄 #${post.id}: ${post.title}"
            }
            binding.tvPosts.text = text
        }

        // Observe errors
        viewModel.errorMessage.observe(this) { error ->
            if (error.isNotEmpty()) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }

        // Fetch posts on button click
        binding.btnFetchPosts.setOnClickListener {
            viewModel.fetchPosts()
        }
    }
}
