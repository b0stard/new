package com.example.demo.repository


import com.example.demo.model.ClickStats
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.time.Instant
@Repository
interface ClickStatsRepository : CrudRepository<ClickStats, String> {


    fun findByPageAndTimestampBetween(page: String, startTime: Instant, endTime: Instant): List<ClickStats>


    fun findByTimestampBetween(startTime: Instant, endTime: Instant): List<ClickStats>

    fun findByPage(page: String): List<ClickStats>

    fun getAllClickStats(): List<ClickStats>
}