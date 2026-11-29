plugins {
    id("com.android.application")
}

android {
    namespace = "com.hasad.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.hasad.app"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            // Lets AGP create a JaCoCo coverage report for the unit tests.
            enableUnitTestCoverage = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// The pipeline calls "jacocoTestReport"; AGP's built-in JaCoCo task does the work.
// Report: app/build/reports/coverage/test/debug/ (index.html and report.xml)
tasks.register("jacocoTestReport") {
    group = "verification"
    description = "Creates the JaCoCo coverage report of the debug unit tests."
    dependsOn("createDebugUnitTestCoverageReport")
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.recyclerview:recyclerview:1.4.0")

    testImplementation("junit:junit:4.13.2")

    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation("androidx.test:rules:1.7.0")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
}
