plugins {
    `jacoco-report-aggregation`
}

group = "org.seong"
version = "0.0.1-SNAPSHOT"
description = "coverage"

dependencies {
    implementation(project(":api"))
    implementation(project(":core"))

    implementation("org.springframework.boot:spring-boot-starter")
}

tasks.withType<Test> {
    finalizedBy(tasks.named<JacocoReport>("testCodeCoverageReport"))
}
