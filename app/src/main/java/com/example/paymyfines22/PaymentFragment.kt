package com.example.paymyfines22

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

class PaymentFragment : Fragment(R.layout.fragment_payment) {

    private lateinit var tvSelectedMethod: TextView
    private lateinit var tvAddVoucher: TextView
    private lateinit var tvTotalAmount: TextView
    private lateinit var buttonPay: MaterialButton

    private var selectedMethod = "Credit / Debit Card"
    private var totalAmount = 0.0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        tvSelectedMethod = view.findViewById(R.id.tvSelectedMethod)
        tvAddVoucher = view.findViewById(R.id.tvAddVoucher)
        tvTotalAmount = view.findViewById(R.id.tvTotalAmount)
        buttonPay = view.findViewById(R.id.buttonPay)

        // Load total from Cart
        totalAmount = CartManager.getCart(requireContext())
            .sumOf { (it.amountDueInCents ?: 0) / 100.0 }

        tvTotalAmount.text = "Total: R%.2f".format(totalAmount)

        // Change Payment Method
        view.findViewById<View>(R.id.tvChange).setOnClickListener {
            PaymentMethodBottomSheet { method ->
                selectedMethod = method
                tvSelectedMethod.text = method
                buttonPay.text = getPayButtonLabel(method)
            }.show(parentFragmentManager, "PaymentMethodSheet")
        }

        // Voucher Coming Later
        tvAddVoucher.setOnClickListener {
            Snackbar.make(view, "Voucher feature coming soon", Snackbar.LENGTH_SHORT).show()
        }

        // Proceed
        /*buttonPay.setOnClickListener {
            findNavController().navigate(R.id.webPaymentFragment)  // will add next step
        }*/
    }

    private fun getPayButtonLabel(method: String): String {
        return when (method) {
            "Credit / Debit Card" -> "Pay with Card"
            "Ozow" -> "Pay with Ozow"
            "Stitch (EFT)" -> "Pay with Stitch"
            else -> "Pay"
        }
    }
}
