package com.example.demo.controller

import com.example.demo.model.ClickEvent
import com.example.demo.service.ClickEventService
import com.example.demo.service.ClickStatsService
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.*

@RestController
@RequestMapping("/api/v1/clicks")
class ClickController(
private val clickEventService: ClickEventService
){
    private val logger = LoggerFactory.getLogger(ClickController::class.java)

    @PostMapping
    fun receiveClick(@Validated @RequestBody clickEventDto: ClickEvent): ResponseEntity<*> {
return try {
    logger.info("Получено clickevent: {}", clickEventDto)


    val clickEvent = ClickEvent(
        id = UUID.randomUUID(),
        userId = clickEventDto.userId,
        page = clickEventDto.page,
        ts = clickEventDto.ts,
        meta = clickEventDto.meta
    )
    clickEventService.saveClickEvent(clickEvent)

    ResponseEntity.status(HttpStatus.CREATED).body("ClickEvent получено и обработано.")
}catch (e:Exception){
    logger.error("Error processing click event: {}", clickEventDto, e)
    ResponseEntity.internalServerError().body("При обработке события click произошла ошибка")
}
    }
}