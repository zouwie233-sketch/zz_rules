# Source package checklist — ZZ's Rules 1.0.9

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

## .gitignore rule

The source package keeps the required exception:

```gitignore
*.jar
!gradle/wrapper/gradle-wrapper.jar
```

## Runtime scope

1.0.9 intentionally keeps only production patch mixins:

- `BallLightningMixin`
- `BallLightningRendererMixin`

Removed from 1.0.9:

- full cast-chain diagnostics
- scroll diagnostics
- packet diagnostics
- entity join diagnostics
- tick spam diagnostics
- fallback per-tick speed controller

## Behavior patch values

- speed: `1.5F`
- bounce limit: `20`
- lifetime: `300 ticks`
- renderer late-life scale start: `290`
- renderer late-life scale offset: `295.0F`

## Packaging hygiene

- [x] no `build/` directory in source package
- [x] no `.class` files in source package
- [x] no copied Iron's Spellbooks JAR
- [x] no fake/stub `net.minecraft`, `net.neoforged`, `org.spongepowered`, `io.redspace` source trees
- [x] no full diagnostic source package remnants
