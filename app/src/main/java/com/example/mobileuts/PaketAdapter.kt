package com.example.mobileuts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PaketAdapter(
    private val list: List<Layanan>,
    private val onClick: (Layanan) -> Unit
) : RecyclerView.Adapter<PaketAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPaket: ImageView = itemView.findViewById(R.id.imgPaket)
        val tvNamaPaket: TextView = itemView.findViewById(R.id.tvNamaPaket)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_paket, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.tvNamaPaket.text = item.nama
        holder.imgPaket.setImageResource(item.gambar)

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }
}