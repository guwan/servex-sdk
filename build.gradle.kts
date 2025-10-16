plugins {
    kotlin("jvm") version "2.2.10"
}

group = "top.knos.servex"
version = "1.0-SNAPSHOT"

repositories {
    maven { url = uri("https://maven.aliyun.com/nexus/content/groups/public/") }
    maven { url = uri("https://maven.aliyun.com/repository/spring/") }

    maven {
        url = uri("https://s01.oss.sonatype.org/content/repositories/snapshots")
        mavenContent {
            snapshotsOnly()
        }
    }
    mavenCentral()
    maven { url = uri("https://repo.spring.io/milestone") }
    maven { url = uri("https://repo.spring.io/snapshot") }
}

dependencies {
    implementation("io.vertx:vertx-web:4.4.6")
    implementation("io.vertx:vertx-service-factory:4.4.6")
    implementation("io.vertx:vertx-web-openapi:4.4.6")
    implementation("io.vertx:vertx-web-validation:4.4.6")
    implementation("org.apache.logging.log4j:log4j-core:2.20.0")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}