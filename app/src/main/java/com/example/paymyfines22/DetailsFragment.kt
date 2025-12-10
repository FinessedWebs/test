package com.example.paymyfines22



import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.navigation.fragment.findNavController
import com.example.paymyfines22.R
import com.example.paymyfines22.IForceItem
import com.google.android.material.button.MaterialButton
import com.google.android.material.bottomsheet.BottomSheetDialog

class DetailsFragment : Fragment(R.layout.fragment_details) {

    private val args: DetailsFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val fine: IForceItem = args.fine  // ✅ Corrected

        val textChargeTitle = view.findViewById<TextView>(R.id.textChargeTitle)
        val textIssuingAuthority = view.findViewById<TextView>(R.id.textIssuingAuthority)
        val textNoticeNumber = view.findViewById<TextView>(R.id.textNoticeNumber)
        val textOffenceDate = view.findViewById<TextView>(R.id.textOffenceDate)
        val textOffenceLocation = view.findViewById<TextView>(R.id.textOffenceLocation)
        val textAmountDue = view.findViewById<TextView>(R.id.textAmountDue)
        val buttonAddToCart = view.findViewById<MaterialButton>(R.id.buttonAddToCart)

        textChargeTitle.text = fine.chargeDescriptions?.firstOrNull() ?: "Traffic Offence"
        textIssuingAuthority.text = "Issued By: ${fine.issuingAuthority}"
        textNoticeNumber.text = "Notice: ${fine.noticeNumber}"
        textOffenceDate.text = "Date: ${fine.offenceDate}"
        textOffenceLocation.text = "Location: ${fine.offenceLocation}"

        val rands = (fine.amountDueInCents ?: 0) / 100.0
        textAmountDue.text = "R%.2f".format(rands)

        buttonAddToCart.setOnClickListener {

            // Add to cart locally
            CartManager.addToCart(requireContext(), fine)

// ✅ Tell MainActivity to refresh cart badge
            (requireActivity() as MainActivity).updateCartBadge()

// ✅ Play tiny bounce animation
            (requireActivity() as MainActivity).animateCartIcon()


            // ✅ Show bottom sheet feedback
            val sheetView = layoutInflater.inflate(R.layout.bottomsheet_added_to_cart, null)
            val bottomSheet = com.google.android.material.bottomsheet.BottomSheetDialog(requireContext())
            bottomSheet.setContentView(sheetView)

            val sheetSummary = sheetView.findViewById<TextView>(R.id.textFineSummary)
            val sheetGoToCart = sheetView.findViewById<MaterialButton>(R.id.buttonGoToCart)

            sheetSummary.text = "${fine.chargeDescriptions?.firstOrNull() ?: "Violation"} • R%.2f"
                .format((fine.amountDueInCents ?: 0) / 100.0)

            sheetGoToCart.setOnClickListener {
                bottomSheet.dismiss()
                findNavController().navigate(R.id.cartFragment)
            }

            bottomSheet.show()
        }


    }

    private fun showAddedToCart(fine: IForceItem) {
        val sheetView = layoutInflater.inflate(R.layout.bottomsheet_added_to_cart, null)
        val bottomSheet = BottomSheetDialog(requireContext())
        bottomSheet.setContentView(sheetView)

        val summary = sheetView.findViewById<TextView>(R.id.textFineSummary)
        val goCart = sheetView.findViewById<MaterialButton>(R.id.buttonGoToCart)

        summary.text = "${fine.chargeDescriptions?.firstOrNull()} • R%.2f".format((fine.amountDueInCents ?: 0) / 100.0)

        goCart.setOnClickListener {
            bottomSheet.dismiss()
            findNavController().navigate(R.id.cartFragment)
        }

        bottomSheet.show()
    }
}
