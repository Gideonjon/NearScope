package com.authapp.nearscope.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.authapp.nearscope.R
import com.authapp.nearscope.data.RpcClient
import com.authapp.nearscope.databinding.FragmentContractBinding
import kotlinx.coroutines.launch
import java.util.UUID


class ContractFragment : Fragment() {

    private lateinit var binding: FragmentContractBinding
    private lateinit var contractId: String

    companion object {
        fun newInstance(contract: String) = ContractFragment().apply {
            arguments = Bundle().apply { putString("c", contract) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        contractId = requireArguments().getString("c")!!
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentContractBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.contractName.text = contractId

        binding.viewCallBtn.setOnClickListener {
            lifecycleScope.launch {
                val response = RpcClient.api.call(
                    mapOf(
                        "jsonrpc" to "2.0",
                        "id" to UUID.randomUUID().toString(),
                        "method" to "query",
                        "params" to mapOf(
                            "request_type" to "call_function",
                            "account_id" to contractId,
                            "method_name" to binding.methodInput.text.toString(),
                            "args_base64" to ""
                        )
                    )
                )
                binding.output.text = response.toString()
            }
        }

        binding.debugTxBtn.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.container, DebugFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}