package com.balance.service.model

import java.math.BigDecimal

data class ModifyAmountOutputPayload(
    val account: String,
    val updatedBalance: BigDecimal
)
