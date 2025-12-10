/*
package com.example.paymyfines22

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class InfringementAdapter :
    ListAdapter<IForceItem, InfringementAdapter.InfringementViewHolder>(DiffCallback()) {

    class InfringementViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val noticeNumber: TextView = itemView.findViewById(R.id.textNoticeNumber)
        private val offenceDate: TextView = itemView.findViewById(R.id.textOffenceDate)
        private val amountDue: TextView = itemView.findViewById(R.id.textAmountDue)

        fun bind(item: IForceItem) {
            noticeNumber.text = "Notice: ${item.noticeNumber}"
            offenceDate.text = "Date: ${item.offenceDate}"
            amountDue.text = "Amount: R${(item.amountDueInCents ?: 0) / 100}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InfringementViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_infringement, parent, false)
        return InfringementViewHolder(view)
    }

    override fun onBindViewHolder(holder: InfringementViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<IForceItem>() {
        override fun areItemsTheSame(oldItem: IForceItem, newItem: IForceItem) =
            oldItem.noticeNumber == newItem.noticeNumber

        override fun areContentsTheSame(oldItem: IForceItem, newItem: IForceItem) =
            oldItem == newItem
    }
}
*/
