package com.example.demo.repository

import com.example.demo.model.ClickStats
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.Instant
@Repository
interface ClickAggregatorRepository : JpaRepository<ClickStats, Long> {
    // Найти статистику по странице за определенный период
    fun findByPageAndTimestampBetween(page: String, startTime: Instant, endTime: Instant): List<ClickStats>

    // Получить общую статистику по всем страницам за период
    fun findByTimestampBetween(startTime: Instant, endTime: Instant): List<ClickStats>

    // Получить последнюю статистику по странице
    fun findTopByPageOrderByTimestampDesc(page: String): ClickStats?
}