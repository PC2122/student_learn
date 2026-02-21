package com.course.android.week10

import android.os.Bundle
import com.course.android.BaseActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.course.android.databinding.ActivityWeek10Binding

/**
 * WEEK 10: RecyclerView and Adapters
 *
 * Steps to use RecyclerView:
 * 1. Add RecyclerView to XML layout ✅
 * 2. Create item layout (item_fruit.xml) ✅
 * 3. Create data model (Fruit.kt) ✅
 * 4. Create Adapter (FruitAdapter.kt) ✅
 * 5. Set LayoutManager and Adapter here ← we do this step now
 */
class Week10Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek10Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek10Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 10 - RecyclerView"

        // Step 5a: Create sample data
        val fruits = listOf(
            Fruit("🍎", "Apple", "A sweet red fruit, rich in fiber."),
            Fruit("🍌", "Banana", "A yellow fruit, great source of potassium."),
            Fruit("🍊", "Orange", "A citrus fruit, high in Vitamin C."),
            Fruit("🍇", "Grapes", "Small round fruits, often used for wine."),
            Fruit("🍓", "Strawberry", "A red heart-shaped berry, very sweet."),
            Fruit("🍍", "Pineapple", "A tropical fruit with a spiky exterior."),
            Fruit("🥭", "Mango", "The king of fruits! Sweet and juicy."),
            Fruit("🍒", "Cherry", "Small, round fruits, often red or dark purple."),
            Fruit("🫐", "Blueberry", "Small blue berry, packed with antioxidants."),
            Fruit("🍑", "Peach", "A fuzzy, sweet summer fruit.")
        )

        // Step 5b: Set LayoutManager (LinearLayoutManager = vertical list)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        // Step 5c: Set the Adapter
        binding.recyclerView.adapter = FruitAdapter(fruits)
    }
}
