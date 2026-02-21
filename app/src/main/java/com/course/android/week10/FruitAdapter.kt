package com.course.android.week10

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.course.android.databinding.ItemFruitBinding

/**
 * WEEK 10: RecyclerView Adapter
 *
 * Adapter = bridge between data list and RecyclerView.
 * It creates ViewHolder objects and binds data to them.
 *
 * 3 key methods you MUST override:
 * 1. onCreateViewHolder() → inflate the item layout
 * 2. onBindViewHolder()   → set data into views
 * 3. getItemCount()       → total number of items
 */
class FruitAdapter(private val fruits: List<Fruit>) :
    RecyclerView.Adapter<FruitAdapter.FruitViewHolder>() {

    /**
     * ViewHolder: holds references to views in one row.
     * Much more efficient than calling findViewById() repeatedly.
     */
    inner class FruitViewHolder(val binding: ItemFruitBinding) :
        RecyclerView.ViewHolder(binding.root)

    // Step 1: Create a new ViewHolder (inflate the row layout)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FruitViewHolder {
        val binding = ItemFruitBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FruitViewHolder(binding)
    }

    // Step 2: Bind data to views in the ViewHolder
    override fun onBindViewHolder(holder: FruitViewHolder, position: Int) {
        val fruit = fruits[position]
        holder.binding.tvEmoji.text = fruit.emoji
        holder.binding.tvFruitName.text = fruit.name
        holder.binding.tvFruitDesc.text = fruit.description
    }

    // Step 3: Return how many items are in the list
    override fun getItemCount(): Int = fruits.size
}
