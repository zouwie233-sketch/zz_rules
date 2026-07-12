# Build verification record

## Completed static checks

- Required GitHub-ready source files present and non-empty
- `gradle-wrapper.jar` is a valid ZIP/JAR and contains `GradleWrapperMain.class`
- `.gitignore` preserves `gradle/wrapper/gradle-wrapper.jar`
- Mixin JSON parses and exactly matches the four packaged mixin source classes
- Java sources pass a Java 21 syntax/API-shape compilation check
- Fire Arrow target classes and method signatures were confirmed against Iron's Spells 'n Spellbooks 1.21.1-3.15.4
- Fire Arrow original return values confirmed: speed `2.0F`, radius `3.0F`
- Expanded `neoforge.mods.toml` parses successfully
- GitHub Actions YAML parses successfully
- No ordinary JAR, compiled class, `build/`, or `.gradle/` content is included in this source package

## Full Gradle build path

GitHub Actions runs:

```text
python3 scripts/verify_source_package.py
./gradlew --no-daemon --stacktrace clean build
./gradlew --no-daemon --stacktrace verifySourceLayout verifyBuiltJar
```

The local packaging environment could not download the Gradle distribution because outbound DNS/network access to `services.gradle.org` was unavailable. Therefore this record does not claim that dependency resolution completed locally. The source tree includes the complete wrapper and CI workflow needed to perform the full build on GitHub.
