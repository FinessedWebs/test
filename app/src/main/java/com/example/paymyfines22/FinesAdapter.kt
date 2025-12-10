package com.example.paymyfines22

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.paymyfines22.IForceItem

class FinesAdapter(
    private var items: List<IForceItem>,
    private val onItemClick: (IForceItem) -> Unit
) : RecyclerView.Adapter<FinesAdapter.FineViewHolder>() {

    inner class FineViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textRef: TextView = view.findViewById(R.id.textRef)
        val textCharge: TextView = view.findViewById(R.id.textCharge)
        val textDate: TextView = view.findViewById(R.id.textDate)
        val textAmount: TextView = view.findViewById(R.id.textAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FineViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fine, parent, false)
        return FineViewHolder(view)
    }

    override fun onBindViewHolder(holder: FineViewHolder, position: Int) {
        val fine = items[position]

        holder.textRef.text = "Notice: ${fine.noticeNumber ?: "N/A"}"
        holder.textCharge.text = fine.chargeDescriptions?.joinToString(", ") ?: "No description"
        holder.textDate.text = "Date: ${fine.offenceDate ?: "--"}"

        val rands = (fine.amountDueInCents ?: 0) / 100.0
        holder.textAmount.text = "R%.2f".format(rands)

        holder.itemView.setOnClickListener { onItemClick(fine) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<IForceItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
