package com.example.paymyfines22

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.paymyfines22.IForceItem
import com.example.paymyfines22.R

class CartAdapter(
    private var items: MutableList<IForceItem>,
    private val onRemoveClick: (IForceItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textCharge: TextView = view.findViewById(R.id.textCharge)
        val textAmount: TextView = view.findViewById(R.id.textAmount)
        val textReference: TextView = view.findViewById(R.id.cartFineReference)
        val textDescription: TextView = view.findViewById(R.id.cartFineDescription)
        val buttonRemove: ImageButton = view.findViewById(R.id.btnRemoveFromCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val fine = items[position]

        // Charge Title
        holder.textCharge.text = fine.chargeDescriptions?.firstOrNull() ?: "Traffic Violation"

        // Reference / Notice #
        holder.textReference.text = "Notice: ${fine.noticeNumber ?: "--"}"

        // Offence / location description
        holder.textDescription.text = fine.offenceLocation ?: "No location provided"

        // Convert cents -> Rands
        val amountRands = (fine.amountDueInCents ?: 0) / 100.0
        holder.textAmount.text = "R%.2f".format(amountRands)

        // Remove from cart
        holder.buttonRemove.setOnClickListener {
            onRemoveClick(fine)
        }
    }

    override fun getItemCount(): Int = items.size

    fun update(newItems: List<IForceItem>) {
        items = newItems.toMutableList()
        notifyDataSetChanged()
    }
}
