import org.jetbrains.kotlin.gradle.targets.js.npm.NpmExtension
import org.jetbrains.kotlin.gradle.targets.wasm.npm.WasmNpmExtension

plugins {
    kotlin("jvm") version "2.5.0" apply false
    kotlin("multiplatform") version "2.5.0" apply false
    kotlin("plugin.serialization") version "2.5.0" apply false
    id("com.vanniktech.maven.publish") version "0.37.0" apply false
    id("com.gradle.plugin-publish") version "2.2.1" apply false
    id("dev.detekt") version "2.0.0-alpha.8"
}

allprojects {
    group = "dev.quwac.kagiroi"
    version = providers.gradleProperty("version").getOrElse("0.1.0-SNAPSHOT")
}

NpmExtension[rootProject].apply {
    override("diff", "8.0.3")
    override("glob", "14.0.6")
    override("minimatch", "11.0.10")
    override("mysql2", "3.27.0")
    override("serialize-javascript", "7.1.4")
    override("tedious", "20.4.4")
    if (providers.environmentVariable("KAGIROI_DIR").isPresent) {
        lockFileDirectory.set(layout.projectDirectory.dir("kotlin-js-store/kagiroi-source"))
    }
}

gradle.projectsEvaluated {
    WasmNpmExtension[rootProject].apply {
        override("diff", "8.0.3")
        override("glob", "14.0.6")
        override("minimatch", "11.0.10")
        override("serialize-javascript", "7.1.4")
        if (providers.environmentVariable("KAGIROI_DIR").isPresent) {
            lockFileDirectory.set(layout.projectDirectory.dir("kotlin-js-store/kagiroi-source/wasm"))
        }
    }
}

configurations.matching { it.name == "detekt" || it.name == "detektPlugins" }.configureEach {
    resolutionStrategy.dependencySubstitution {
        substitute(module("org.lz4:lz4-java")).using(module("at.yawk.lz4:lz4-java:1.16.0"))
        substitute(module("com.google.guava:guava")).using(module("com.google.guava:guava:33.8.0-jre"))
    }
}

dependencies {
    detektPlugins("dev.detekt:detekt-rules-ktlint-wrapper:2.0.0-alpha.8")
}

detekt {
    toolVersion = "2.0.0-alpha.8"
    source.setFrom(
        files("build.gradle.kts", "settings.gradle.kts"),
        layout.projectDirectory.dir("integration-tests/native-security-export"),
        subprojects.map { files(it.layout.projectDirectory.dir("src"), it.buildFile) },
    )
    config.setFrom(layout.projectDirectory.file("config/detekt/detekt.yml"))
    buildUponDefaultConfig = true
    basePath.set(rootDir)
}

tasks.named<dev.detekt.gradle.Detekt>("detekt") {
    include("**/*.kt", "**/*.kts")
    exclude("integration-tests/native-security-export/**/build/**")
    exclude("integration-tests/native-security-export/**/.gradle/**")
}
