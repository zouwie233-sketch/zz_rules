# ZZ's Rules 1.0.10

GitHub-ready source project for:

- Minecraft 1.21.1
- NeoForge 21.1.234
- Java 21
- Iron's Spells 'n Spellbooks 1.21.1-3.15.4

## Included behavior patches

### Ball Lightning

- Speed: `0.6F -> 1.5F`
- Block-bounce removal threshold: `6 -> 20`
- Lifetime: `100 -> 300 ticks`
- Client renderer late-life scale timing: `90/95 -> 290/295`

### Fire Arrow / 爆裂炽热箭

- Projectile speed: `2.0F -> 2.2F`
- Explosion/AOE radius: `3.0F -> 4.0F`
- Projectile lifetime: unchanged (`300 ticks`, inherited from the original projectile system)
- Direct damage: unchanged
- AOE damage multiplier/falloff: unchanged
- Existing Iron's spell configuration/global damage multiplier remains authoritative

## Performance design

- No global entity scan
- No world-tick event
- No per-tick fallback controller
- No cast-packet tracing
- No spell-chain diagnostics
- Only constant/return-value patches in methods already called by Iron's
- Compact startup logging only

## Build

Windows:

```bat
gradlew.bat clean build --stacktrace --no-daemon
```

Linux/macOS/GitHub Actions:

```bash
./gradlew clean build --stacktrace --no-daemon
```

The build also runs:

- `verifySourceLayout`
- `verifyBuiltJar`

Runtime JAR:

```text
build/libs/zz_rules-1.0.10.jar
```

The `-sources.jar` file is for source browsing and must not be placed in the Minecraft `mods` directory.
