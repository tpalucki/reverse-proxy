plugins {
    kotlin("jvm") version "2.3.21"
}

group = "io.github.tpalucki"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // logging
    implementation("io.github.oshai:kotlin-logging-jvm:7.0.3")
    implementation("ch.qos.logback:logback-classic:1.5.18")

    // javalin - http client
    implementation("io.javalin:javalin:7.2.2")
    testImplementation("io.javalin:javalin-testtools:7.2.2")

    // test dependencies
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
