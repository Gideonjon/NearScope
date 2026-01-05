package com.authapp.nearscope.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.authapp.nearscope.R
import com.authapp.nearscope.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.inspectButton.setOnClickListener {
            val contract = binding.contractInput.text.toString()
            if (contract.isNotBlank()) {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.container, ContractFragment.newInstance(contract))
                    .addToBackStack(null)
                    .commit()
            }
        }
    }
}