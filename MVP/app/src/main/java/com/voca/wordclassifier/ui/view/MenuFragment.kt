package com.voca.wordclassifier.ui.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.voca.wordclassifier.R
import com.voca.wordclassifier.databinding.FragmentMenuBinding

class MenuFragment : Fragment(R.layout.fragment_menu) {
    
    private var _binding: FragmentMenuBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentMenuBinding.bind(view)

        binding.btn1stTime.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_triageFragment)
        }

        binding.btnReview.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_reviewFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
