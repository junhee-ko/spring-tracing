package me.jko.springtracing

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController {

    private val log = LoggerFactory.getLogger(this::class.java)

    @GetMapping("/hello")
    fun hello(): String {
        log.info("Hello !!")

        return "Hello"
    }
}