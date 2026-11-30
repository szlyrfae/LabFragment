package com.athirah.myapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.athirah.myapplication.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val name = arguments?.getString("NAME") ?: "No name"
        val age = arguments?.getInt("AGE") ?: "No Age"

        binding.tvName.text = "Hello, $name, Age: $age"
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    companion object {
        fun newInstance(name: String, age: Int): ProfileFragment {
            return ProfileFragment().apply {
                arguments = Bundle().apply {
                    putString("NAME", name)
                    putInt("AGE", age)
                }
            }
        }
    }
}