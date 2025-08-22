import com.example.demo.model.ClickEvent
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.kafka.listener.CommonErrorHandler
import org.springframework.stereotype.Component

@Configuration
class KafkaConfig {

    @Bean
    fun kafkaListenerContainerFactory(): ConcurrentKafkaListenerContainerFactory<String, ClickEvent> {
        val factory = ConcurrentKafkaListenerContainerFactory<String, ClickEvent>()
        factory.setCommonErrorHandler(myErrorHandler())
        return factory
    }

    @Bean
    fun myErrorHandler(): CommonErrorHandler {
        return object : CommonErrorHandler {
             fun handleRecord(
                thrownException: Exception,
                record: ConsumerRecord<*, *>?
            ) {

                println("Запись об обработке ошибок: $record, exception: ${thrownException.message}")

            }

             fun handleBatch(
                thrownException: Exception,
                data: MutableList<ConsumerRecord<*, *>>?,
                consumer: org.apache.kafka.clients.consumer.Consumer<*, *>?
            ) {

                println("Пакет обработки ошибок: ${thrownException.message}")

            }

             fun isRecoverable(record: ConsumerRecord<*, *>?) = false

        }
    }
}

@Component
class MyKafkaListener {

    @KafkaListener(topics = ["my-topic"])
    fun listen(record: ConsumerRecord<String, ClickEvent>) {

        try {
            val clickEvent = record.value()
            println("Полученное сообщение: $clickEvent")
        } catch (e: Exception) {

            println("Сообщение об ошибке при обработке: ${e.message}")
            throw e
        }
    }
}