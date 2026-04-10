plugins {
    id("java")
    kotlin("jvm")
    id("dev.zacsweers.metro") version "0.13.2"
}

group = "org.example"
version = "1.0-SNAPSHOT"

metro {
    generateContributionHintsInFir = true
    generateContributionProviders = true
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation(kotlin("stdlib-jdk8"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}