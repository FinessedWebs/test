package com.example.paymyfines22

import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class SettingsFragment : Fragment() {

    private lateinit var prefs: android.content.SharedPreferences

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)

        prefs = requireContext().getSharedPreferences("paymyfines_prefs", Context.MODE_PRIVATE)

        val toolbar = view.findViewById<MaterialToolbar>(R.id.topAppBar)
        val logoutButton = view.findViewById<MaterialButton>(R.id.btnLogout)

        // Back navigation
        toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        logoutButton.setOnClickListener {
            showLogoutConfirmationDialog()
        }

        return view
    }

    private fun showLogoutConfirmationDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Confirm Logout")
            .setMessage("Are you sure you want to log out?")
            .setPositiveButton("Yes") { _, _ -> logoutUser() }
            .setNegativeButton("Cancel", null)
            .setCancelable(true)
            .show()
    }

    private fun logoutUser() {
        prefs.edit().clear().apply()
        Toast.makeText(requireContext(), "You have been logged out", Toast.LENGTH_SHORT).show()

        // Navigate back to the login fragment
        findNavController().navigate(R.id.loginFragment)
    }
}
