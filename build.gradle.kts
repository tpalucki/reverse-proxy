plugins {
    kotlin("jvm") version "2.3.21"
}

group = "io.github.tpalucki"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.oshai:kotlin-logging-jvm:7.0.3")
    implementation("io.javalin:javalin-bundle:7.2.2")
    implementation("com.sksamuel.hoplite:hoplite-core:3.0.0.RC3")
    implementation("com.sksamuel.hoplite:hoplite-yaml:3.0.0.RC3")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
