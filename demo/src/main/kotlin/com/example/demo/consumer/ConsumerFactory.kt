package com.example.kafka.consumer

import com.example.demo.model.ClickEvent
import com.example.demo.repository.PostgresRepository
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class KafkaConsumer(
    private val postgresRepository: PostgresRepository
) {

    private val logger = LoggerFactory.getLogger(KafkaConsumer::class.java)

    @KafkaListener(
        topics = ["clicks.incoming"],
        groupId = "clicks-group",
        containerFactory = "jsonKafkaListenerContainerFactory"
    )
    fun listen(event: ClickEvent) {
        logger.info(" Получено событие: {}", event)

        try {
            postgresRepository.save(event)
            logger.info(" Событие сохранено: {}", event.id)
        } catch (ex: Exception) {
            logger.error(" Ошибка при сохранении события: {}", event.id, ex)
            throw ex
        }
    }
}
