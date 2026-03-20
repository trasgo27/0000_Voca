package com.voca.wordclassifier.ui.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.voca.wordclassifier.R
import com.voca.wordclassifier.databinding.FragmentReviewBinding

class ReviewFragment : Fragment(R.layout.fragment_review) {
    private var _binding: FragmentReviewBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentReviewBinding.bind(view)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
