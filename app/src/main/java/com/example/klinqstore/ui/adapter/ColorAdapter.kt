package com.example.klinqstore.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.klinqstore.data.model.ProductColor
import com.example.klinqstore.databinding.ItemColorBinding

class ColorAdapter(
    private val colors: List<ProductColor>,
    private val onClick: (ProductColor) -> Unit
) : RecyclerView.Adapter<ColorAdapter.ColorViewHolder>() {

    inner class ColorViewHolder(val binding: ItemColorBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ColorViewHolder {
        val binding = ItemColorBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ColorViewHolder(binding)
    }

    override fun getItemCount() = colors.size

    override fun onBindViewHolder(holder: ColorViewHolder, position: Int) {

        val item = colors[position]

        holder.binding.txtColor.text = item.value

        Glide.with(holder.itemView.context)
            .load(item.swatch_url)
            .circleCrop()
            .into(holder.binding.imgColor)

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }
}