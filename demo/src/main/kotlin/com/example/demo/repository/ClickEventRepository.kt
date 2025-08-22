package com.example.demo.repository

import com.example.demo.model.ClickEvent
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.Instant
import java.util.UUID
@Repository
interface ClickEventRepository : JpaRepository<ClickEvent, UUID> {


    // Поиск событий в диапазоне времени с пагинацией
    fun findByTsBetween(startTime: Instant, endTime: Instant, pageable: Pageable): Page<ClickEvent>

    // Поиск событий по userId и диапазону времени с пагинацией
    fun findByUserIdAndTsBetween(
        userId: String,
        startTime: Instant,
        endTime: Instant,
        pageable: Pageable
    ): Page<ClickEvent>

    fun saveClickEvent(clickEvent: ClickEvent): ClickEvent
}