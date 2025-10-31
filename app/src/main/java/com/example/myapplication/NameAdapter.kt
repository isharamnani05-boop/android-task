package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemNameBinding

class NameAdapter(private val names: List<Name>) : RecyclerView.Adapter<NameAdapter.NameViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NameViewHolder {
        val binding = ItemNameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NameViewHolder, position: Int) {
        holder.bind(names[position])
    }

    override fun getItemCount() = names.size

    inner class NameViewHolder(private val binding: ItemNameBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(name: Name) {
            binding.nameTextView.text = name.name
        }
    }
}