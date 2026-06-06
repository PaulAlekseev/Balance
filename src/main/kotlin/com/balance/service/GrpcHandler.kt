package com.balance.service

import com.balance.converter.toGeneral
import com.balance.converter.toProto
import com.balance.grpc.*
import net.devh.boot.grpc.server.service.GrpcService

@GrpcService
class GrpcHandler(
    private val checkBalanceHandler: CheckBalanceHandler,
    private val checkExistingHandler: CheckExistingHandler,
    private val modifyAmountHandler: ModifyAmountHandler
) : BalanceServiceGrpcKt.BalanceServiceCoroutineImplBase() {

    override suspend fun checkBalance(request: InputEventWrapperCheckBalance): OutputEventWrapperCheckBalance {
        val generalRequest = request.toGeneral()
        return checkBalanceHandler.handle(generalRequest).toProto()
    }

    override suspend fun checkExistence(request: InputEventWrapperCheckExistence): OutputEventWrapperCheckExistence {
        val generalRequest = request.toGeneral()
        return checkExistingHandler.handle(generalRequest).toProto()
    }

    override suspend fun modifyAmount(request: InputEventWrapperModifyAmount): OutputEventWrapperModifyAmount {
        val generalEvent = request.toGeneral()
        return modifyAmountHandler.handle(generalEvent).toProto()
    }
}