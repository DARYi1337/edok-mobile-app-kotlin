package com.nutritionhelper.ui.tracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nutritionhelper.databinding.FragmentTrackerBinding

class TrackerFragment : Fragment() {
    private var _binding: FragmentTrackerBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Обработчик клика на аватар для открытия профиля
        binding.ivAvatar.setOnClickListener {
            openProfile()
        }
    }
    
    private fun openProfile() {
        // Открываем профиль через MainActivity
        val activity = activity as? com.nutritionhelper.ui.main.MainActivity
        activity?.loadProfileFragment()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


