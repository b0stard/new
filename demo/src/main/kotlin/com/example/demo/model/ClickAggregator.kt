import java.time.Instant

data class ClickAggregator(
    val page: String,
    val startTime: Instant,
    val endTime: Instant
)