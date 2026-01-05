package com.authapp.nearscope.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.authapp.nearscope.data.RpcClient
import com.authapp.nearscope.databinding.FragmentDebugBinding
import kotlinx.coroutines.launch


class DebugFragment : Fragment() {

    private lateinit var binding: FragmentDebugBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentDebugBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.debugBtn.setOnClickListener {
            lifecycleScope.launch {
                val txHash = binding.txInput.text.toString()
                val result = RpcClient.api.call(
                    mapOf(
                        "jsonrpc" to "2.0",
                        "id" to UUID.randomUUID().toString(),
                        "method" to "EXPERIMENTAL_tx_status",
                        "params" to listOf(txHash, "testnet")
                    )
                )
                binding.debugOutput.text = result.toString()
            }
        }
    }
}