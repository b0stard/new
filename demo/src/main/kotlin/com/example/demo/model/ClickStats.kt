package com.example.demo.model

import java.time.Instant

data class ClickStats(
    val page: String,
    val clickCount: Long,
    val timestamp: Instant
)