plugins {
    java
}

group = "org.bargsten"
version = "0.1.0"

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("org.wiremock:wiremock:3.13.2")
}

tasks.jar {
    archiveBaseName.set("wiremock-health-endpoint-logging-filter")
}
