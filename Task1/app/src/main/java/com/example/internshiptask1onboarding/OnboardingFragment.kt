package com.example.internshiptask1onboarding

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment

class OnboardingFragment : Fragment(R.layout.fragment_onboarding) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnContinue = view.findViewById<android.widget.Button>(R.id.btnContinue)
        btnContinue.setOnClickListener {
            Toast.makeText(requireContext(), "Onboarding Complete!", Toast.LENGTH_SHORT).show()
        }
    }
}