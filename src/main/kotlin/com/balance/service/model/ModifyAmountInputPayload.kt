package com.balance.service.model

import java.math.BigDecimal

data class ModifyAmountInputPayload(
    val account: String,
    val operationType: OperationType,
    val amount: BigDecimal
) {
    enum class OperationType { INCREMENT, DECREMENT }
}
