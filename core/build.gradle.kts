plugins {
    kotlin("plugin.jpa") version "1.9.25"
}

group = "org.seong"
version = "0.0.1-SNAPSHOT"
description = "core"

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("com.h2database:h2")
}

allOpen {
    annotation("jakarta.persistence.Entity")
    annotation("jakarta.persistence.MappedSuperclass")
    annotation("jakarta.persistence.Embeddable")
}
