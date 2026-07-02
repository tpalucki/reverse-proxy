package io.github.tpalucki

import io.github.oshai.kotlinlogging.KotlinLogging
import io.javalin.Javalin

val logger = KotlinLogging.logger {}

fun main() {
    val app =
        Javalin
            .create { config ->
                config.routes.get("/") { ctx -> ctx.result("Hello World") }
            }.start(7070)

    logger.info { "Reverse Proxy started at port: ${app.port()}!" }
}
