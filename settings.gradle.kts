plugins {
    // 로컬에 JDK 21 이 없으면 Gradle 이 자동으로 내려받도록 함
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "careerlog-api"
