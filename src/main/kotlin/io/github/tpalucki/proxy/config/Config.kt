package io.github.tpalucki.io.github.tpalucki.proxy.config

data class Config(
    val proxy: ProxyConfig,
)

data class ProxyConfig(
    val port: Int,
    val paths: List<ProxyPath>,
)

typealias ProxyPath = String
