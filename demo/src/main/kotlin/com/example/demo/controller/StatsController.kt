package com.example.demo.controller

import com.example.demo.service.ClickStatsService
import org.slf4j.LoggerFactory
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.Instant

@RestController
@RequestMapping("/api/v1/stats")
class StatsController(
    private val clickStatsService: ClickStatsService
) {
    private val logger = LoggerFactory.getLogger(StatsController::class.java)

    @GetMapping
    fun getStats(
        @RequestParam(required = false) page: String?,
        @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) @RequestParam(required = false) startTime: Instant?,
        @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) @RequestParam(required = false) endTime: Instant?
    ): ResponseEntity<*> {
        return try {
            logger.info("Получен запрос stats со страницы: {}, startTime: {}, endTime: {}", page, startTime, endTime)

            val stats = when {
                page != null && startTime != null && endTime != null -> clickStatsService.findByPageAndTimestampBetween(
                    page,
                    startTime,
                    endTime

                )
                page != null -> clickStatsService.findByPage(page)
                startTime != null && endTime != null -> clickStatsService.findByTimestampBetween(startTime, endTime)
                else -> clickStatsService.getAllClickStats()
            }

            if (stats.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Stats по заданным критериям не найдена.")
            }

            ResponseEntity.ok(stats)

        } catch (e: Exception) {
            logger.error("Запрос stats обработки ошибок", e)
            ResponseEntity.internalServerError().body("При обработке запроса произошла ошибка")
        }
    }
}