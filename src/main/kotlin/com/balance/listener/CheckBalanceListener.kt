package com.balance.listener

import com.balance.service.CheckBalanceHandler
import com.balance.service.model.CheckBalanceInputPayload
import com.balance.service.model.InputEventWrapper
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.apache.kafka.clients.producer.ProducerRecord
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class CheckBalanceListener(
    private val checkBalanceHandler: CheckBalanceHandler,
    @Value("\${kafka.output.check-balance.topic}")
    private val responseTopic: String,
    private val objectMapper: ObjectMapper,
    private val kafkaTemplate: KafkaTemplate<String, String>
) {

    @KafkaListener(
        topics = ["\${kafka.input.check-balance.topic}"],
        groupId = "\${kafka.input.check-balance.group-id}",
        containerFactory = "kafkaListenerContainerFactory"
    )
    fun consumeMessage(message: String) {
        val eventObject = objectMapper.readValue<InputEventWrapper<CheckBalanceInputPayload>>(message)
        val result = checkBalanceHandler.handle(eventObject)
        val outputString = objectMapper.writeValueAsString(result)
        val responseRecord = ProducerRecord<String, String>(responseTopic, outputString)
        kafkaTemplate.send(responseRecord)
    }
}