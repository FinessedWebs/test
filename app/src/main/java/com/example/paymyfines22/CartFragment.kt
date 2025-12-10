package com.example.paymyfines22

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class CartFragment : Fragment(R.layout.fragment_cart) {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var adapter: CartAdapter   // ✅ Add this

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        recyclerView = view.findViewById(R.id.recyclerViewCart)
        tvTotal = view.findViewById(R.id.textTotalAmount)
        val buttonCheckout = view.findViewById<MaterialButton>(R.id.buttonCheckout) // ✅

        var cart = CartManager.getCart(requireContext())

        adapter = CartAdapter(cart.toMutableList()) { item ->
            CartManager.removeFromCart(requireContext(), item)
            cart = CartManager.getCart(requireContext())
            adapter.update(cart)
            updateTotal(tvTotal, cart)
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        updateTotal(tvTotal, cart)

        // ✅ Navigate to PaymentFragment
        buttonCheckout.setOnClickListener {
            findNavController().navigate(R.id.paymentFragment)
        }
    }


    private fun updateTotal(tvTotal: TextView, cart: List<IForceItem>) {
        val total = cart.sumOf { (it.amountDueInCents ?: 0) / 100.0 }
        tvTotal.text = "Total: R%.2f".format(total)
    }

}


