package io.github.tpalucki

import com.sksamuel.hoplite.ConfigException
import com.sksamuel.hoplite.ConfigLoaderBuilder
import com.sksamuel.hoplite.addResourceSource
import io.github.oshai.kotlinlogging.KotlinLogging
import io.javalin.Javalin

val logger = KotlinLogging.logger {}

data class Config(
    val proxy: ProxyConfig,
)

data class ProxyConfig(
    val port: Int,
)

fun main() {
    val config =
        ConfigLoaderBuilder
            .default()
            .addResourceSource("/application.yaml")
            .build()
            .loadConfigOrThrow<Config>()

    val app =
        Javalin
            .create { config ->
                config.routes.get("/") { ctx -> ctx.result("Hello World") }
            }.start(config.proxy.port)

    logger.info { "Reverse Proxy started at port: ${app.port()}!" }
}
