package com.example.demo.service

import com.example.demo.model.ClickEvent
import com.example.demo.repository.ClickEventRepository
import org.slf4j.LoggerFactory
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.Instant

@Service

class ClickEventService(
    private val clickEventRepository: ClickEventRepository
){
    private val logger = LoggerFactory.getLogger(ClickEventService::class.java)

    fun findByTsBetween(startTime: Instant, endTime: Instant, pageable: Pageable): Page<ClickEvent> {
        logger.info("Finding ClickEvents between {} and {} with pageable: {}", startTime, endTime, pageable)
        return clickEventRepository.findByTsBetween(startTime, endTime, pageable)
    }
    fun findByUserIdAndTsBetween(
        userId: String,
        startTime: Instant,
        endTime: Instant,
        pageable: Pageable
    ): Page<ClickEvent> {
        logger.info(
            "Finding ClickEvents for userId {} between {} and {} with pageable: {}",
            userId,
            startTime,
            endTime,
            pageable
        )
        return clickEventRepository.findByUserIdAndTsBetween(userId, startTime, endTime, pageable)
    }
    fun saveClickEvent(clickEvent: ClickEvent): ClickEvent {
        logger.info("Saving ClickEvent: {}", clickEvent)
        return clickEventRepository.saveClickEvent(clickEvent)
    }
}