package com.example.demo.service

import com.example.demo.model.ClickStats

import com.example.demo.repository.ClickStatsRepository
import org.hibernate.query.Page
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.time.Instant

@Service

class ClickStatsService(
    private val clickStatsRepository: ClickStatsRepository
) {
    private val logger = LoggerFactory.getLogger(clickStatsRepository::class.java)

    fun findByPageAndTimestampBetween(page: String, startTime: Instant, endTime: Instant): List<ClickStats> {
        logger.info(
            "Finding ClickStats for page {} between {} and {}",
            page,
            startTime,
            endTime
        )
        return clickStatsRepository.findByPageAndTimestampBetween(page, startTime as Instant, endTime as Instant)
    }

    fun findByTimestampBetween(startTime: Instant, endTime: Instant): List<ClickStats> {
        logger.info("Finding ClickStats between {} and {}", startTime, endTime)
        return clickStatsRepository.findByTimestampBetween(startTime, endTime)
    }

    fun findByPage(page: String): List<ClickStats>{
        logger.info("Getting all ClickStats")
        return clickStatsRepository.findByPage(page)
    }
    fun getAllClickStats(): List<ClickStats> {
        logger.info("Getting all ClickStats")
            return clickStatsRepository.findAll().toList()
    }
}