package com.example.tcgtracker.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tcgtracker.EditCardActivity
import com.example.tcgtracker.R
import com.example.tcgtracker.databinding.ItemCardBinding
import com.example.tcgtracker.model.Card
import java.text.NumberFormat
import java.util.Locale

class CardAdapter : ListAdapter<Card, CardAdapter.CardViewHolder>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Card>() {
            override fun areItemsTheSame(oldItem: Card, newItem: Card): Boolean = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Card, newItem: Card): Boolean = oldItem == newItem
        }
    }

    inner class CardViewHolder(private val binding: ItemCardBinding) : RecyclerView.ViewHolder(binding.root) {
        private val currencyFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

        fun bind(card: Card) {
            binding.tvCardName.text = card.name
            binding.tvCardType.text = card.type
            binding.tvCardPrice.text = currencyFormat.format(card.price)
            if (!card.imageUrl.isNullOrEmpty()) {
                Glide.with(binding.ivCardImage.context)
                    .load(card.imageUrl)
                    .placeholder(R.drawable.image_placeholder)
                    .into(binding.ivCardImage)
            } else {
                binding.ivCardImage.setImageResource(R.drawable.image_placeholder)
            }
            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, EditCardActivity::class.java).apply {
                    putExtra("CARD_ID", card.id)
                }
                context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemCardBinding.inflate(inflater, parent, false)
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
