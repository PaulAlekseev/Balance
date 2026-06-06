package com.balance.repository

import com.balance.entity.BalanceEntity
import org.intellij.lang.annotations.Language
import org.springframework.data.jdbc.repository.query.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import java.math.BigDecimal

interface BalanceRepository : CrudRepository<BalanceEntity, String> {

    @Query(INCREMENT_BALANCE_ON_ACCOUNT)
    fun incrementBalanceOnAccount(@Param("amount") amount: BigDecimal, @Param("account") account: String): BigDecimal

    @Query(DECREMENT_BALANCE_ON_ACCOUNT)
    fun decrementBalanceOnAccount(@Param("amount") amount: BigDecimal, @Param("account") account: String): BigDecimal
}

@Language("Sql")
private const val INCREMENT_BALANCE_ON_ACCOUNT = """
update balance.balance
set balance = balance + :amount
where account = :account
returning balance
"""

@Language("Sql")
private const val DECREMENT_BALANCE_ON_ACCOUNT = """
update balance.balance
set balance = balance - :amount
where account = :account
returning balance
"""
