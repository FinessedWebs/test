package com.example.paymyfines22

import android.app.Dialog
import android.os.Bundle
import android.view.View
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class PaymentMethodBottomSheet(
    private val onSelect: (String) -> Unit
) : BottomSheetDialogFragment() {

    override fun setupDialog(dialog: Dialog, style: Int) {
        val view = layoutInflater.inflate(R.layout.bottomsheet_payment_methods, null)
        dialog.setContentView(view)

        view.findViewById<View>(R.id.optionCard).setOnClickListener {
            onSelect("Credit / Debit Card"); dismiss()
        }
        view.findViewById<View>(R.id.optionOzow).setOnClickListener {
            onSelect("Ozow"); dismiss()
        }
        view.findViewById<View>(R.id.optionStitch).setOnClickListener {
            onSelect("Stitch (EFT)"); dismiss()
        }
    }
}
