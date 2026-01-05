package com.authapp.nearscope.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.authapp.nearscope.utils.ReceiptNode
import com.authapp.nearscope.utils.ReceiptUiNode

class ReceiptAdapter :
    RecyclerView.Adapter<ReceiptAdapter.ReceiptViewHolder>() {

    private val items = mutableListOf<ReceiptUiNode>()

    fun submitTree(root: ReceiptNode) {
        items.clear()
        items.addAll(flatten(root, 0))
        notifyDataSetChanged()
    }

    private fun flatten(
        node: ReceiptNode,
        depth: Int
    ): List<ReceiptUiNode> {
        val result = mutableListOf(ReceiptUiNode(node, depth))
        node.children.forEach {
            result.addAll(flatten(it, depth + 1))
        }
        return result
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReceiptViewHolder {
        val binding = ItemReceiptBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ReceiptViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReceiptViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class ReceiptViewHolder(
        private val binding: ItemReceiptBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(uiNode: ReceiptUiNode) {
            val node = uiNode.node

            binding.root.setPadding(
                uiNode.depth * 48,
                binding.root.paddingTop,
                binding.root.paddingRight,
                binding.root.paddingBottom
            )

            binding.receiptId.text = node.receiptId.take(8)
            binding.receiver.text = node.receiverId
            binding.gas.text = "${node.gasBurnt / 1_000_000_000_000} Tgas"

            binding.statusIndicator.setBackgroundColor(
                if (node.status == ExecutionStatus.SUCCESS)
                    Color.parseColor("#22C55E")
                else
                    Color.parseColor("#EF4444")
            )

            binding.expandIcon.rotation =
                if (uiNode.isExpanded) 90f else 0f

            binding.expandIcon.isVisible = node.children.isNotEmpty()

            binding.expandIcon.setOnClickListener {
                toggle(adapterPosition)
            }
        }
    }

    private fun toggle(position: Int) {
        val node = items[position]
        node.isExpanded = !node.isExpanded

        if (node.isExpanded) {
            val children = flatten(node.node, node.depth + 1)
            items.addAll(position + 1, children)
            notifyItemRangeInserted(position + 1, children.size)
        } else {
            val removed = removeChildren(position)
            notifyItemRangeRemoved(position + 1, removed)
        }

        notifyItemChanged(position)
    }

    private fun removeChildren(position: Int): Int {
        val parentDepth = items[position].depth
        var count = 0

        for (i in position + 1 until items.size) {
            if (items[i].depth <= parentDepth) break
            count++
        }

        repeat(count) { items.removeAt(position + 1) }
        return count
    }
}
