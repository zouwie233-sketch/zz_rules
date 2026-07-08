# ZZ's Rules 1.0.9

Minecraft: 1.21.1  
NeoForge: 21.1.234  
Target mod: Iron's Spells 'n Spellbooks 1.21.1-3.15.4

## Purpose

`zz_rules` is a small NeoForge add-on that patches Iron's Spells 'n Spellbooks Ball Lightning hardcoded behavior.

Version 1.0.9 is the production/cleanup build after the 1.0.8 full trace diagnostic build.

## Gameplay changes kept

- Ball Lightning speed: `0.6F -> 1.5F`
- Ball Lightning block bounce removal threshold: `6 -> 20`
- Ball Lightning lifetime removal threshold: `100 ticks -> 300 ticks`

## 1.0.9 visual fix

Iron's original Ball Lightning renderer starts a late-life scaling animation at `tickCount > 90` with offset `95.0F`, because the original projectile dies near `100 ticks`.

Since ZZ's Rules extends the lifetime to `300 ticks`, 1.0.9 retimes the renderer:

- Renderer late-life scale start: `90 -> 290`
- Renderer late-life scale offset: `95.0F -> 295.0F`

This prevents the projectile from becoming extremely huge during the extended 100-300 tick lifetime while preserving the original final-moment visual effect.

## Diagnostics removed

1.0.8 intentionally traced the full cast chain and wrote many log lines. 1.0.9 removes those heavy diagnostics:

Removed from the runtime package:

- AbstractSpell tracing
- BallLightningSpell cast tracing
- Scroll.use tracing
- CastPacket / QuickCastPacket / OnClientCastPacket tracing
- EntityJoinLevelEvent tracing
- per-projectile tick diagnostic logging
- fallback per-tick speed controller

Kept:

- one startup line
- compact Mixin plugin load line
- actual Ball Lightning behavior patches

## Build

Use the bundled Gradle Wrapper:

```bash
./gradlew --no-daemon build
```

The mod JAR is produced in:

```text
build/libs/zz_rules-1.0.9.jar
```

Use only the main JAR in the Minecraft `mods` folder. Do not place the `-sources.jar` file into `mods`.
