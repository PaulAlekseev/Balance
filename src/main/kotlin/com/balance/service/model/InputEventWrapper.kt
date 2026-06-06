package com.balance.service.model

data class InputEventWrapper<T>(
    val transactionUid: String,
    val payload: T
)
