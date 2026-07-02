package io.github.tpalucki.io.github.tpalucki.proxy

import io.github.oshai.kotlinlogging.KotlinLogging
import io.github.tpalucki.io.github.tpalucki.proxy.config.ConfigLoader
import io.github.tpalucki.io.github.tpalucki.proxy.config.LocalConfigLoader
import io.javalin.Javalin

val logger = KotlinLogging.logger {}

fun main() {
    ReverseProxyApp(
        configLoader = LocalConfigLoader(),
    ).start()
}

class ReverseProxyApp(
    private val configLoader: ConfigLoader,
) {
    fun start() {
        val appConfig = configLoader.load()
        val app =
            Javalin
                .create { javalinConfig ->
                    appConfig.proxy.paths.forEach { proxyPath ->
                        javalinConfig.routes.get(proxyPath) { ctx -> ctx.result("Hello from $proxyPath") }
                    }
                }.start(appConfig.proxy.port)
        logger.info { "Reverse Proxy started at port: ${app.port()}!" }
    }
}
