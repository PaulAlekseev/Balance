package com.balance.controll

import com.balance.service.CheckBalanceHandler
import com.balance.service.CheckExistingHandler
import com.balance.service.ModifyAmountHandler
import com.balance.service.model.CheckBalanceInputPayload
import com.balance.service.model.CheckExistenceInputPayload
import com.balance.service.model.InputEventWrapper
import com.balance.service.model.ModifyAmountInputPayload
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class BalanceController(
    private val checkBalanceHandler: CheckBalanceHandler,
    private val checkExistingHandler: CheckExistingHandler,
    private val modifyAmountHandler: ModifyAmountHandler
) {
    @PostMapping("/check-balance")
    fun checkBalance(@RequestBody body: InputEventWrapper<CheckBalanceInputPayload>) = checkBalanceHandler.handle(body)

    @PostMapping("/check-existence")
    fun checkExistence(@RequestBody body: InputEventWrapper<CheckExistenceInputPayload>) =
        checkExistingHandler.handle(body)

    @PostMapping("/modify-amount")
    fun modifyAmount(@RequestBody body: InputEventWrapper<ModifyAmountInputPayload>) = modifyAmountHandler.handle(body)
}