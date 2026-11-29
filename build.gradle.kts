plugins {
    id("com.android.application") version "9.0.1" apply false
}

// Detekt (static analysis for Kotlin) is run through its command-line tool,
// so it does not depend on the Gradle or Android Gradle Plugin version.
val detektCli: Configuration by configurations.creating

dependencies {
    detektCli("io.gitlab.arturbosch.detekt:detekt-cli:1.23.8")
}

tasks.register<JavaExec>("detekt") {
    group = "verification"
    description = "Runs detekt on the Kotlin Gradle scripts of the project."
    mainClass.set("io.gitlab.arturbosch.detekt.cli.Main")
    classpath = detektCli
    val report = layout.projectDirectory.file("app/build/reports/detekt/detekt.html").asFile
    args = listOf(
        "--input", "build.gradle.kts,settings.gradle.kts,app/build.gradle.kts",
        "--report", "html:${report.path}",
    )
}
