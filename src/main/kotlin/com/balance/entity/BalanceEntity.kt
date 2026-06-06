package com.balance.entity

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import java.math.BigDecimal

@Table(schema = "balance", value = "balance")
data class BalanceEntity(
    @Id
    val account: String,
    val balance: BigDecimal
)
