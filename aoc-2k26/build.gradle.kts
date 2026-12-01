plugins {
    kotlin("jvm") version "2.4.21"
}

group = "dev.pkolosinski"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("io.kotest:kotest-runner-junit6:6.2.7")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}