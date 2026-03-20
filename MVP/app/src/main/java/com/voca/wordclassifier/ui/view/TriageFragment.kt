package com.voca.wordclassifier.ui.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.voca.wordclassifier.R
import com.voca.wordclassifier.databinding.FragmentTriageBinding

class TriageFragment : Fragment(R.layout.fragment_triage) {
    private var _binding: FragmentTriageBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentTriageBinding.bind(view)
        
        // Button logic will be added in Phase 4
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
