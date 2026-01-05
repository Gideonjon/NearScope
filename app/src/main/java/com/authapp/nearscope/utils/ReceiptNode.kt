package com.authapp.nearscope.utils

data class ReceiptNode(
    val receiptId: String,
    val predecessorId: String,
    val receiverId: String,
    val status: ExecutionStatus,
    val gasBurnt: Long,
    val logs: List<String>,
    val children: MutableList<ReceiptNode> = mutableListOf()
)

enum class ExecutionStatus {
    SUCCESS,
    FAILURE,
    UNKNOWN
}
data class ReceiptUiNode(
    val node: ReceiptNode,
    val depth: Int,
    var isExpanded: Boolean = true
)
