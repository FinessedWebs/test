package com.example.paymyfines22

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.paymyfines22.api.ApiBackend
import com.example.paymyfines22.api.AuthApi
import com.example.paymyfines22.api.SignupRequest
import com.example.paymyfines22.databinding.FragmentSignupBinding
import kotlinx.coroutines.launch

class SignupFragment : Fragment(R.layout.fragment_signup) {

    private lateinit var binding: FragmentSignupBinding

    // ✅ Correct way — explicitly create the API instance from Retrofit
    private val api: AuthApi by lazy { ApiBackend.retrofit.create(AuthApi::class.java) }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentSignupBinding.bind(view)

        binding.buttonSignup.setOnClickListener {
            val request = SignupRequest(
                fullName = binding.editFullName.text.toString(),
                email = binding.editEmail.text.toString(),
                idNumber = binding.editIdNumber.text.toString(),
                password = binding.editPassword.text.toString()
            )

            lifecycleScope.launch {
                try {
                    val response = api.signup(request)
                    if (response.isSuccessful) {
                        Toast.makeText(requireContext(), "Signup successful", Toast.LENGTH_SHORT).show()
                        findNavController().navigate(R.id.action_signupFragment_to_loginFragment)
                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Signup failed: ${response.message()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        requireContext(),
                        "Error: ${e.localizedMessage}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        binding.textGoToLogin.setOnClickListener {
            findNavController().navigate(R.id.action_signupFragment_to_loginFragment)
        }
    }
}
