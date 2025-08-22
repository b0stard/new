package com.example.demo.model

import jakarta.persistence.Embeddable
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "click_events")
data class ClickEvent(
    @Id
    val id: UUID = UUID.randomUUID(),
    val userId: String,
    val page: String,
    val ts: Instant,
    val meta: MetaData? = null
)
@Embeddable
data class MetaData(
    val ua: String? = null
)