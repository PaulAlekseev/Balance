package com.balance.service.model

data class CheckBalanceOutputPayload(
    val account: String,
    val result: Result
) {
    enum class Result { BALANCE_DOES_NOT_EXIST, NOT_ENOUGH_FUNDS, SUCCESS }
}

