package com.example.demo.config

import com.example.demo.model.ClickEvent
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.apache.kafka.clients.consumer.Consumer
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.kafka.listener.CommonErrorHandler


@Configuration
class KafkaConfig {

    private val logger = LoggerFactory.getLogger(KafkaConfig::class.java)

    @Bean
    fun kafkaListenerContainerFactory(): ConcurrentKafkaListenerContainerFactory<String, ClickEvent> {
        return ConcurrentKafkaListenerContainerFactory<String, ClickEvent>().apply {
            setCommonErrorHandler(myErrorHandler())
        }
    }

    @Bean
    fun myErrorHandler(): CommonErrorHandler {
        return object : CommonErrorHandler {

            fun handleRecord(
                ex: Exception,
                record: ConsumerRecord<*, *>?,
                consumer: Consumer<*, *>
            ) {
                logger.error("Ошибка при обработке записи: $record", ex)
            }

             fun handleBatch(
                thrownException: Exception,
                records: MutableList<ConsumerRecord<*, *>>?,
                consumer: Consumer<*, *>?
            ) {
                logger.error("Ошибка при обработке пакета: {}", thrownException.message, thrownException)
            }

             fun isRecoverable(record: ConsumerRecord<*, *>?): Boolean {
                return false
            }
        }
    }
}
