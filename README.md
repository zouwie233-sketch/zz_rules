# ZZ's Rules 1.0.8 - Ball Lightning Full Cast Trace

Minecraft: 1.21.1  
NeoForge: 21.1.234  
Target runtime dependency: Iron's Spells 'n Spellbooks 1.21.1-3.15.4

This is a GitHub-ready source package for `zz_rules`.

## What this build does

Version 1.0.8 is a diagnostic build for tracing Iron's Spells & Spellbooks Ball Lightning casting and projectile runtime paths.

It traces:

- Scroll use
- Player right-click item event
- Cast packet handlers
- `AbstractSpell.attemptInitiateCast`
- `AbstractSpell.castSpell`
- `AbstractSpell.onCast`
- `BallLightningSpell.onCast`
- Entity join events
- `AbstractMagicProjectile.shoot`
- `AbstractMagicProjectile.tick`
- `BallLightning` constructor / tick / speed / bounce / lifetime constants

It avoids global entity scans.

## GitHub build

The repository includes the complete Gradle Wrapper files:

- `gradle/wrapper/gradle-wrapper.jar`
- `gradle/wrapper/gradle-wrapper.properties`
- `gradlew`
- `gradlew.bat`

GitHub Actions workflow:

```text
.github/workflows/build-mod.yml
```

The workflow runs:

```bash
./gradlew --no-daemon build
```

## Important `.gitignore` rule

The project ignores normal jar files, but keeps the Gradle wrapper jar:

```gitignore
*.jar
!gradle/wrapper/gradle-wrapper.jar
```

Do not delete `gradle/wrapper/gradle-wrapper.jar`.


## 1.0.8 GitHub build fix note

This source package intentionally does **not** use `dependencyResolutionManagement { repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS) }` in `settings.gradle`. NeoForge ModDevGradle adds project-level repositories such as `Mojang Minecraft Libraries` while applying the plugin. Enforcing `FAIL_ON_PROJECT_REPOS` makes Gradle fail during configuration before Java compilation starts.

Keep repository declarations in `pluginManagement` only unless you are deliberately changing the NeoForge build model.
