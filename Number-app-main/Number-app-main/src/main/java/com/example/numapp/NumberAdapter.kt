package com.example.numapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.numapp.databinding.ItemNumberBinding
class NumberAdapter(private val list: List<Number>) :
    RecyclerView.Adapter<NumberAdapter.NumberViewHolder>() {

    inner class NumberViewHolder(val binding: ItemNumberBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NumberViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemNumberBinding.inflate(inflater, parent, false)
        return NumberViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NumberViewHolder, position: Int) {
        val item = list[position]
        holder.binding.englishText.text = item.englishName
        holder.binding.arabicText.text = item.arabicName
        holder.binding.numberImage.setImageResource(item.imageRes)
    }

    override fun getItemCount(): Int = list.size
}