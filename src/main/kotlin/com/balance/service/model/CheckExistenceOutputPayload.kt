package com.balance.service.model

data class CheckExistenceOutputPayload(
    val account: String,
    val result: Result
) {
    enum class Result { EXISTS, NOT_EXISTS }
}
