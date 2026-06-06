package com.balance.converter

import com.balance.grpc.*
import com.balance.service.model.*
import com.balance.service.model.CheckBalanceInputPayload
import com.balance.service.model.CheckBalanceOutputPayload
import com.balance.service.model.CheckExistenceInputPayload
import com.balance.service.model.CheckExistenceOutputPayload
import com.balance.service.model.ModifyAmountInputPayload
import com.balance.service.model.ModifyAmountOutputPayload
import java.math.BigDecimal

fun InputEventWrapperCheckBalance.toGeneral() = InputEventWrapper(
    transactionUid = this.transactionUid,
    payload = CheckBalanceInputPayload(
        account = this.payload.account,
        amount = BigDecimal(this.payload.amount)
    )
)

fun OutputEventWrapper<CheckBalanceOutputPayload>.toProto() = OutputEventWrapperCheckBalance.newBuilder()
    .setTransactionUid(this.transactionUid)
    .setPayload(
        com.balance.grpc.CheckBalanceOutputPayload.newBuilder()
            .setAccount(this.payload.account)
            .setResult(this.payload.result.name)
    )
    .build()

fun InputEventWrapperCheckExistence.toGeneral() = InputEventWrapper(
    transactionUid = this.transactionUid,
    payload = CheckExistenceInputPayload(
        account = this.payload.account
    )
)

fun OutputEventWrapper<CheckExistenceOutputPayload>.toProto() = OutputEventWrapperCheckExistence.newBuilder()
    .setTransactionUid(this.transactionUid)
    .setPayload(
        com.balance.grpc.CheckExistenceOutputPayload.newBuilder()
            .setAccount(this.payload.account)
            .setResult(this.payload.result.name)
            .build()
    )
    .build()

fun InputEventWrapperModifyAmount.toGeneral() = InputEventWrapper(
    transactionUid = this.transactionUid,
    payload = ModifyAmountInputPayload(
        account = this.payload.account,
        operationType = ModifyAmountInputPayload.OperationType.valueOf(this.payload.operationType),
        amount = BigDecimal(this.payload.amount)
    )
)

fun OutputEventWrapper<ModifyAmountOutputPayload>.toProto() = OutputEventWrapperModifyAmount.newBuilder()
    .setTransactionUid(this.transactionUid)
    .setPayload(
        com.balance.grpc.ModifyAmountOutputPayload.newBuilder()
            .setAccount(this.payload.account)
            .setUpdatedBalance(this.payload.updatedBalance.toPlainString())
            .build()
    )
    .build()
