package io.github.tpalucki.io.github.tpalucki.proxy.config

import com.sksamuel.hoplite.ConfigLoaderBuilder
import com.sksamuel.hoplite.addResourceSource

class LocalConfigLoader : ConfigLoader {
    override fun load(): Config =
        ConfigLoaderBuilder
            .default()
            .addResourceSource("/application.yaml")
            .build()
            .loadConfigOrThrow<Config>()
}
