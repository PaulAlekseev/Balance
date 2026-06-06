package com.balance.listener

import com.balance.service.CheckExistingHandler
import com.balance.service.model.CheckExistenceInputPayload
import com.balance.service.model.InputEventWrapper
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.apache.kafka.clients.producer.ProducerRecord
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class CheckExistingListener(
    private val objectMapper: ObjectMapper,
    private val checkExistingHandler: CheckExistingHandler,
    @Value("\${kafka.output.check-existing.topic}")
    private val responseTopic: String,
    private val kafkaTemplate: KafkaTemplate<String, String>
) {

    @KafkaListener(
        topics = ["\${kafka.input.check-existing.topic}"],
        groupId = "\${kafka.input.check-existing.group-id}",
        containerFactory = "kafkaListenerContainerFactory"
    )
    fun consumeMessage(message: String) {
        val eventObject = objectMapper.readValue<InputEventWrapper<CheckExistenceInputPayload>>(message)
        val result = checkExistingHandler.handle(eventObject)
        val outputString = objectMapper.writeValueAsString(result)
        val responseRecord = ProducerRecord<String, String>(responseTopic, outputString)
        kafkaTemplate.send(responseRecord)
    }
}