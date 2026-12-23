plugins {
    java
}

repositories {
    mavenCentral()
}

// Spring Boot is added in Milestone 2.
dependencies {
    implementation(project(":engine"))
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
