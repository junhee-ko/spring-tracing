package me.jko.springtracing

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringTracingApplication

fun main(args: Array<String>) {
    runApplication<SpringTracingApplication>(*args)
}
