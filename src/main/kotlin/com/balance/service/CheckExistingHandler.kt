package com.balance.service

import com.balance.repository.BalanceRepository
import com.balance.service.model.CheckExistenceInputPayload
import com.balance.service.model.CheckExistenceOutputPayload
import com.balance.service.model.InputEventWrapper
import com.balance.service.model.OutputEventWrapper
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Component

@Component
class CheckExistingHandler(
    private val balanceRepository: BalanceRepository,
) {

    fun handle(eventObject: InputEventWrapper<CheckExistenceInputPayload>): OutputEventWrapper<CheckExistenceOutputPayload> {
        val balance = balanceRepository.findByIdOrNull(eventObject.payload.account)
        val result = when {
            balance == null -> CheckExistenceOutputPayload.Result.NOT_EXISTS
            else -> CheckExistenceOutputPayload.Result.EXISTS
        }
        val payload = CheckExistenceOutputPayload(
            account = eventObject.payload.account,
            result = result
        )
        return OutputEventWrapper(transactionUid = eventObject.transactionUid, payload = payload)
    }
}