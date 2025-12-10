package com.example.paymyfines22

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.paymyfines22.api.ApiBackend
import com.example.paymyfines22.api.AuthApi
import com.example.paymyfines22.api.LoginRequest
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginFragment : Fragment() {

    // ✅ Explicitly tell Kotlin the type for lazy
    private val api: AuthApi by lazy { ApiBackend.retrofit.create(AuthApi::class.java) }
    private val prefs by lazy { requireContext().getSharedPreferences("paymyfines_prefs", 0) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val v = inflater.inflate(R.layout.fragment_login, container, false)

        val emailInput = v.findViewById<EditText>(R.id.editTextEmail)
        val passwordInput = v.findViewById<EditText>(R.id.editTextPassword)
        val buttonLogin = v.findViewById<MaterialButton>(R.id.buttonLogin)
        val textGoToSignup = v.findViewById<TextView>(R.id.textGoToSignup)

        textGoToSignup.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_signupFragment)
        }

        buttonLogin.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            loginUser(email, password)
        }

        return v
    }

    private fun loginUser(email: String, password: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = api.login(LoginRequest(email, password))

                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!

                    // ✅ Save token & user info locally
                    prefs.edit()
                        .putString("jwt_token", body.token)
                        .putString("user_name", body.fullName)
                        .putString("user_email", body.email)
                        .putString("id_number", body.idNumber)
                        .apply()

                    withContext(Dispatchers.Main) {
                        Toast.makeText(requireContext(), "Login successful", Toast.LENGTH_SHORT).show()
                        findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(requireContext(), "Invalid credentials", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
