# Source package checklist — ZZ's Rules 1.0.10

## Required GitHub-ready files

- [x] `gradle/wrapper/gradle-wrapper.jar`
- [x] `gradle/wrapper/gradle-wrapper.properties`
- [x] `gradlew`
- [x] `gradlew.bat`
- [x] `build.gradle`
- [x] `settings.gradle`
- [x] `gradle.properties`
- [x] `src/`
- [x] `.github/workflows/build-mod.yml`
- [x] `.gitignore`
- [x] `.gitignore` exception: `!gradle/wrapper/gradle-wrapper.jar`

## Functional scope

- [x] Ball Lightning speed `1.5`
- [x] Ball Lightning bounce threshold `20`
- [x] Ball Lightning lifetime `300 ticks`
- [x] Ball Lightning renderer lifetime synchronization
- [x] Fire Arrow speed `2.2`
- [x] Fire Arrow radius `4.0`
- [x] Fire Arrow damage path untouched
- [x] Fire Arrow lifetime untouched

## Performance scope

- [x] No global entity scan
- [x] No world-tick listener
- [x] No per-projectile tick correction
- [x] No packet/cast-chain tracing
- [x] No repeated runtime diagnostic logging

## Build verification

The project defines and runs:

```text
verifySourceLayout
verifyBuiltJar
clean build
```

GitHub Actions additionally checks the generated runtime JAR for metadata, mixin configuration, and the two Fire Arrow mixin classes.
