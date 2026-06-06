package com.balance.listener

import com.balance.service.ModifyAmountHandler
import com.balance.service.model.InputEventWrapper
import com.balance.service.model.ModifyAmountInputPayload
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.apache.kafka.clients.producer.ProducerRecord
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class ModifyAmountListener(
    private val modifyAmountHandler: ModifyAmountHandler,
    @Value("\${kafka.output.modify-amount.topic}")
    private val responseTopic: String,
    private val kafkaTemplate: KafkaTemplate<String, String>,
    private val objectMapper: ObjectMapper,
) {

    @KafkaListener(
        topics = ["\${kafka.input.modify-amount.topic}"],
        groupId = "\${kafka.input.modify-amount.group-id}",
        containerFactory = "kafkaListenerContainerFactory"
    )
    fun consumeMessage(message: String) {
        val eventObject = objectMapper.readValue<InputEventWrapper<ModifyAmountInputPayload>>(message)
        val result = modifyAmountHandler.handle(eventObject)
        val outputString = objectMapper.writeValueAsString(result)
        val responseRecord = ProducerRecord<String, String>(responseTopic, outputString)
        kafkaTemplate.send(responseRecord)
    }
}