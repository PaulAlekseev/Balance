package com.balance.service.model

data class OutputEventWrapper<T>(
    val transactionUid: String,
    val payload: T
)
