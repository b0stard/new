package com.example.demo.repository

import com.example.demo.model.ClickEvent
import com.example.demo.model.MetaData
import org.slf4j.LoggerFactory
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository
import java.sql.ResultSet
import java.time.Instant
import java.util.*

@Repository
class PostgresRepository(
    private val jdbcTemplate: JdbcTemplate
) {

    private val logger = LoggerFactory.getLogger(PostgresRepository::class.java)

    fun findAll(from: Instant, to: Instant): List<ClickEvent> {
        val sql = "SELECT * FROM click_events WHERE ts BETWEEN ? AND ?"

        return jdbcTemplate.query(sql, { rs, _ -> mapRow(rs) }, from, to)
    }

    fun save(event: ClickEvent) {
        val sql = "INSERT INTO click_events (id, user_id, page, ts, ua) VALUES (?, ?, ?, ?, ?)"
        jdbcTemplate.update(
            sql,
            event.id,
            event.userId,
            event.page,
            event.ts,
            event.meta?.ua
        )
    }

    private fun mapRow(rs: ResultSet): ClickEvent {
        return ClickEvent(
            id = UUID.fromString(rs.getString("id")),
            userId = rs.getString("user_id"),
            page = rs.getString("page"),
            ts = rs.getTimestamp("ts").toInstant(),
            meta = MetaData(
                ua = rs.getString("ua")
            )
        )
    }
}
