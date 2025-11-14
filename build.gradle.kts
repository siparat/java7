import org.gradle.kotlin.dsl.implementation

plugins {
    id("java")
    id("org.springframework.boot") version "3.4.3"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "ru.siparat"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.telegram:telegrambots-client:9.2.0")
    implementation("org.telegram:telegrambots-longpolling:9.2.0")
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter:4.0.0-M3")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

buildscript {
    repositories {
        maven {
            url = uri("https://repo.spring.io/plugins-snapshot")
        }
    }
    dependencies {
        classpath("io.spring.gradle:dependency-management-plugin:<<snapshot-version>>")
    }
}

apply(plugin = "io.spring.dependency-management")