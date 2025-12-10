package com.example.paymyfines22

import android.content.Context
import android.widget.Toast
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object CartManager {

    private const val PREF_CART = "cart_items"

    fun addToCart(context: Context, item: IForceItem) {
        val cart = getCart(context).toMutableList()
        if (!cart.any { it.noticeNumber == item.noticeNumber }) {
            cart.add(item)
            saveCart(context, cart)
        }
    }


    fun removeFromCart(context: Context, item: IForceItem) {
        val cart = getCart(context).toMutableList()
        cart.removeAll { it.noticeNumber == item.noticeNumber }
        saveCart(context, cart)
    }

    fun getCart(context: Context): List<IForceItem> {
        val prefs = context.getSharedPreferences("paymyfines_prefs", Context.MODE_PRIVATE)
        val json = prefs.getString(PREF_CART, "[]")
        return Gson().fromJson(json, object : TypeToken<List<IForceItem>>() {}.type)
    }

    fun saveCart(context: Context, cart: List<IForceItem>) {
        val prefs = context.getSharedPreferences("paymyfines_prefs", Context.MODE_PRIVATE)
        prefs.edit().putString(PREF_CART, Gson().toJson(cart)).apply()
    }

    fun getTotal(context: Context): Double {
        return getCart(context).sumOf { (it.amountDueInCents ?: 0) / 100.0 }
    }
}

