package com.course.android.week5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.course.android.R

/**
 * HomeFragment - shown when 'Home' button is tapped.
 *
 * A Fragment must override onCreateView() to return its layout.
 * Use fragment_home.xml as the layout.
 */
class HomeFragment : Fragment() {

    // onCreateView is called to inflate the fragment's view
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate means: convert the XML file into a View object
        return inflater.inflate(R.layout.fragment_home, container, false)
    }
}
