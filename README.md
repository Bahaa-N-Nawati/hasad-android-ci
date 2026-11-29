# Hasad – Shop Food Delivery (Android)

![Android Shopping App CI](https://github.com/EzzdeenShamaly/hasad-android-ci/actions/workflows/android-ci.yml/badge.svg)

Hasad is a small Android shopping app written in **Java and XML**. It has a splash screen, a sign-up form, a "Finish!" screen and a list of food categories (fish, vegetables, meat) with the number of items in the cart.

This repository is used for the **CI/CD Lab Activity – Lab 2: Android E-commerce App CI** (Software Engineering – Practical).

## CI pipeline

The pipeline is defined in [`.github/workflows/android-ci.yml`](.github/workflows/android-ci.yml) and runs with **GitHub Actions**.

**When it runs**

- on every push to `main`, `develop` or any `feature/**` branch
- on every pull request to `main` or `develop`

**Jobs**

| Job | Runs on | What it does |
|---|---|---|
| Code Quality Checks | ubuntu-latest | Android Lint (`./gradlew lintDebug`) and Detekt (`./gradlew detekt`), and uploads both reports |
| Unit Tests | ubuntu-latest | Runs the JUnit tests (`./gradlew testDebugUnitTest`) and creates a JaCoCo coverage report |
| Instrumented Tests | ubuntu-latest + Android emulator | Runs the Espresso tests (`./gradlew connectedDebugAndroidTest`) on API 28, 30 and 33 in parallel (matrix) |
| Build Debug APK | ubuntu-latest | Builds `app-debug.apk` and uploads it as an artifact |

```
Code Quality Checks ──┬──> Unit Tests ──> Build Debug APK
                      └──> Instrumented Tests (API 28 | 30 | 33)
```

A job only starts when the job it needs has passed, so a lint error stops the pipeline before any test or build runs.

**Artifacts** (download them from the run page)

- `lint-results` and `detekt-results`: code quality reports
- `unit-test-results` and `jacoco-report`: test results and coverage
- `instrumented-test-results-api-XX`: emulator test results for each API level
- `app-debug`: the debug APK

## Code quality tools

- **Android Lint** checks the Java code, the layouts and the resources.
- **Detekt** is a static analyzer for Kotlin. The app code is Java, so Detekt checks the project's Kotlin Gradle scripts (`*.gradle.kts`). It runs through the Detekt command-line tool (`detekt-cli 1.23.8`) from a Gradle task in the root `build.gradle.kts`.

## Tests

| Type | Location | Tests |
|---|---|---|
| Unit (JUnit 4) | `app/src/test/java` | `CategoryTest`, `CategoryRepositoryTest` – category values, items in the cart, the default list |
| Instrumented (Espresso) | `app/src/androidTest/java` | `SignUpFlowTest` – the sign-up form and the move to the Finish screen; `CategoriesScreenTest` – the title, the categories and the cart label |

## Run the checks locally

```bash
./gradlew lintDebug detekt
./gradlew testDebugUnitTest jacocoTestReport
./gradlew connectedDebugAndroidTest   # needs an emulator or a phone
./gradlew assembleDebug
```
