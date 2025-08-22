import com.example.demo.model.ClickEvent
import com.example.demo.model.ClickStats
import com.example.demo.repository.ClickAggregatorRepository
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.support.Acknowledgment
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class ClickAggregatorService(
    private val clickAggregatorRepository: ClickAggregatorRepository
) {

    private val logger = LoggerFactory.getLogger(ClickAggregatorService::class.java)

    @KafkaListener(topics = ["clicks.incoming"], groupId = "\${kafka.consumer.group-id}")
    fun listen(clickEvent: ClickEvent, acknowledgment: Acknowledgment) {
        try {
            logger.info("Received click event: {}", clickEvent)

            val lastStats = clickAggregatorRepository.findTopByPageOrderByTimestampDesc(clickEvent.page)
            val previousCount = lastStats?.clickCount ?: 0

            val newClickCount = previousCount + 1
            val newStats = ClickStats(page = clickEvent.page, clickCount = newClickCount, timestamp = Instant.now())


            clickAggregatorRepository.save(newStats)

            acknowledgment.acknowledge()
        } catch (e: Exception) {
            logger.error("Error processing click event: {}", clickEvent, e)
            throw e
        }
    }
}
