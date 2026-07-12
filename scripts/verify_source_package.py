#!/usr/bin/env python3
"""Static integrity checks for the GitHub-ready ZZ's Rules source tree."""

from __future__ import annotations

import json
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]

REQUIRED_FILES = [
    "gradle/wrapper/gradle-wrapper.jar",
    "gradle/wrapper/gradle-wrapper.properties",
    "gradlew",
    "gradlew.bat",
    "build.gradle",
    "settings.gradle",
    "gradle.properties",
    ".gitignore",
    ".github/workflows/build-mod.yml",
    "src/main/java/com/zz/rules/ZZRules.java",
    "src/main/java/com/zz/rules/mixin/BallLightningMixin.java",
    "src/main/java/com/zz/rules/mixin/BallLightningRendererMixin.java",
    "src/main/java/com/zz/rules/mixin/FireArrowProjectileMixin.java",
    "src/main/java/com/zz/rules/mixin/FireArrowSpellMixin.java",
    "src/main/java/com/zz/rules/mixin/ZZRulesMixinPlugin.java",
    "src/main/resources/META-INF/neoforge.mods.toml",
    "src/main/resources/zz_rules.mixins.json",
]

EXPECTED_MIXINS = {
    "BallLightningMixin",
    "BallLightningRendererMixin",
    "FireArrowProjectileMixin",
    "FireArrowSpellMixin",
}

FORBIDDEN_DIR_NAMES = {"build", ".gradle", "out", "run", "runs", ".idea"}


def fail(message: str) -> None:
    print(f"[FAIL] {message}", file=sys.stderr)
    raise SystemExit(1)


def main() -> None:
    for relative in REQUIRED_FILES:
        path = ROOT / relative
        if not path.is_file() or path.stat().st_size == 0:
            fail(f"missing or empty required file: {relative}")

    wrapper = ROOT / "gradle/wrapper/gradle-wrapper.jar"
    try:
        with zipfile.ZipFile(wrapper) as archive:
            if "org/gradle/wrapper/GradleWrapperMain.class" not in archive.namelist():
                fail("gradle-wrapper.jar does not contain GradleWrapperMain")
    except zipfile.BadZipFile as exc:
        fail(f"invalid gradle-wrapper.jar: {exc}")

    ignore_text = (ROOT / ".gitignore").read_text(encoding="utf-8")
    if "*.jar" not in ignore_text:
        fail(".gitignore does not ignore ordinary JAR files")
    if "!gradle/wrapper/gradle-wrapper.jar" not in ignore_text:
        fail(".gitignore does not preserve gradle-wrapper.jar")

    mixin_path = ROOT / "src/main/resources/zz_rules.mixins.json"
    try:
        mixin_config = json.loads(mixin_path.read_text(encoding="utf-8"))
    except json.JSONDecodeError as exc:
        fail(f"invalid zz_rules.mixins.json: {exc}")

    configured = set(mixin_config.get("mixins", []))
    if configured != EXPECTED_MIXINS:
        fail(f"unexpected mixin set: {sorted(configured)}")

    for mixin_name in EXPECTED_MIXINS:
        java_file = ROOT / f"src/main/java/com/zz/rules/mixin/{mixin_name}.java"
        if not java_file.is_file():
            fail(f"configured mixin has no Java source: {mixin_name}")

    for path in ROOT.rglob("*"):
        if any(part in FORBIDDEN_DIR_NAMES for part in path.relative_to(ROOT).parts):
            fail(f"generated/development directory must not be packaged: {path.relative_to(ROOT)}")
        if path.is_file() and path.suffix == ".class":
            fail(f"compiled class must not be included in source package: {path.relative_to(ROOT)}")
        if path.is_file() and path.suffix == ".jar" and path != wrapper:
            fail(f"ordinary JAR must not be included in source package: {path.relative_to(ROOT)}")

    settings = (ROOT / "settings.gradle").read_text(encoding="utf-8")
    if "FAIL_ON_PROJECT_REPOS" in settings:
        fail("settings.gradle reintroduced FAIL_ON_PROJECT_REPOS, which breaks ModDevGradle")

    props = (ROOT / "gradle.properties").read_text(encoding="utf-8")
    if "mod_version=1.0.10" not in props:
        fail("gradle.properties mod_version is not 1.0.10")

    print("[PASS] source package static integrity checks completed")


if __name__ == "__main__":
    main()
