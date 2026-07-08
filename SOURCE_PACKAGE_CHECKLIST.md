# ZZ's Rules 1.0.8 Source Package Checklist

Required GitHub-ready files included:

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

`.gitignore` intentionally ignores normal `*.jar` files but keeps the wrapper jar:

```gitignore
*.jar
!gradle/wrapper/gradle-wrapper.jar
```

Packaging checks performed before export:

- No compiled `.class` files in `src/`
- No `build/` directory in the source zip
- No Iron's Spells & Spellbooks jar bundled in the repository
- No fake compile stubs under `src/main/java/org`, `src/main/java/net/neoforged`, `src/main/java/net/minecraft`, or `src/main/java/io/redspace`
- Mixin config entries have matching Java files
- Gradle wrapper files are present
- GitHub Actions uses `./gradlew --no-daemon build`


## Fix 1 static check

- `settings.gradle` no longer contains `dependencyResolutionManagement.repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)`.
- Reason: NeoForge ModDevGradle adds required project repositories, including Mojang libraries, during plugin application.
- `.gitignore` still ignores ordinary `*.jar` but keeps `!gradle/wrapper/gradle-wrapper.jar`.
- GitHub Actions uses `./gradlew --no-daemon --stacktrace build` so future failures include useful diagnostics.
