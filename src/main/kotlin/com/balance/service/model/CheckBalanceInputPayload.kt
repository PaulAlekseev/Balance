package com.balance.service.model

import java.math.BigDecimal

data class CheckBalanceInputPayload(
    val account: String,
    val amount: BigDecimal
)
