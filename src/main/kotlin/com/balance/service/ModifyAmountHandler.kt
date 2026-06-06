package com.balance.service

import com.balance.repository.BalanceRepository
import com.balance.service.model.InputEventWrapper
import com.balance.service.model.ModifyAmountInputPayload
import com.balance.service.model.ModifyAmountOutputPayload
import com.balance.service.model.OutputEventWrapper
import org.springframework.stereotype.Component

@Component
class ModifyAmountHandler(
    private val balanceRepository: BalanceRepository
) {

    fun handle(eventObject: InputEventWrapper<ModifyAmountInputPayload>): OutputEventWrapper<ModifyAmountOutputPayload> {
        val updatedBalance = when (eventObject.payload.operationType) {
            ModifyAmountInputPayload.OperationType.INCREMENT -> {
                balanceRepository.incrementBalanceOnAccount(
                    amount = eventObject.payload.amount,
                    account = eventObject.payload.account
                )
            }

            ModifyAmountInputPayload.OperationType.DECREMENT -> {
                balanceRepository.decrementBalanceOnAccount(
                    amount = eventObject.payload.amount,
                    account = eventObject.payload.account
                )
            }
        }
        val payload = ModifyAmountOutputPayload(
            account = eventObject.payload.account,
            updatedBalance = updatedBalance
        )
        return OutputEventWrapper(transactionUid = eventObject.transactionUid, payload = payload)
    }
}