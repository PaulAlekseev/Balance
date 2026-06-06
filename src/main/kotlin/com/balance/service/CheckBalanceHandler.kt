package com.balance.service

import com.balance.repository.BalanceRepository
import com.balance.service.model.CheckBalanceInputPayload
import com.balance.service.model.CheckBalanceOutputPayload
import com.balance.service.model.InputEventWrapper
import com.balance.service.model.OutputEventWrapper
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Component

@Component
class CheckBalanceHandler(
    private val balanceRepository: BalanceRepository,
) {

    fun handle(eventObject: InputEventWrapper<CheckBalanceInputPayload>): OutputEventWrapper<CheckBalanceOutputPayload> {
        val balance = balanceRepository.findByIdOrNull(eventObject.payload.account)
        val result = when {
            balance == null -> CheckBalanceOutputPayload.Result.BALANCE_DOES_NOT_EXIST
            balance.balance < eventObject.payload.amount -> CheckBalanceOutputPayload.Result.NOT_ENOUGH_FUNDS
            else -> CheckBalanceOutputPayload.Result.SUCCESS
        }
        val payload = CheckBalanceOutputPayload(
            account = eventObject.payload.account,
            result = result
        )
        return OutputEventWrapper(transactionUid = eventObject.transactionUid, payload = payload)
    }
}