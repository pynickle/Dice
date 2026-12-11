# Dice

[![CurseForge](https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/dice-renewed)

**Dice** is a Minecraft mod for **Fabric** and **NeoForge** that adds throwable six-sided dice (D6) in 16 colors. Right-click to throw a die into the world — it tumbles, settles, and shows the rolled face for ten seconds before disappearing in a puff of smoke.

## Features

- 16 colored D6 dice (`white_d6`, `orange_d6`, `magenta_d6`, …, `black_d6`), grouped in their own creative mode tab.
- Right-click a dice item to throw the die in the direction you are looking (10-tick cooldown, stacks to 1).
- The thrown die is tinted with the item's color, rolls to a random face (1–6), and despawns after 200 ticks.
- Crafting recipes for every color.
- English and Simplified Chinese translations included.
- No server-side feature is required beyond the mod itself, and no extra dependencies are needed on Minecraft 26.x (the Architectury API dependency was removed in 2.0.0).

## Supported Versions & Branches

Only the latest Minecraft version is actively maintained. Older version branches are kept in this repository for history (see that branch's `gradle.properties` for the exact patch version and dependency versions):

| Minecraft Version | Branch | Java | Loaders | Status |
| --- | --- | --- | --- | --- |
| `26.4` | `master` | Java 25 | Fabric, NeoForge | Active (Primary) |
| `26.1.x` | `26.1.2` | Java 25 | Fabric, NeoForge | Previous 26.x release |
| `1.21.11` | `1.21.11` | Java 21 | Fabric, NeoForge | Legacy |
| `1.21.5`–`1.21.7`, `1.21.1` | `1.21.5`, `1.21.6`, `1.21.7`, `Architectury-1.21.1` | Java 21 | Fabric, NeoForge | Legacy |

## Dependencies

- **Fabric:** Fabric Loader `>=0.20.1` and Fabric API for Minecraft 26.4.
- **NeoForge:** NeoForge `26.4.0.16-beta` or later.
- **Java:** Java 25.

## Development & Building

- This branch (`master`) targets **Minecraft 26.4** on **Java 25** (Architectury multi-loader layout: `common`, `fabric`, `neoforge`, using `dev.architectury.loom-no-remap` — no mappings and no Architectury API at runtime on 26.x).
- Compile all modules:

```powershell
$env:JAVA_HOME = "D:\Program Files\Eclipse Adoptium\graalvm-jdk-25.0.3+9.1"
.\gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava
```

- Build the mod jars for both loaders:

```powershell
.\gradlew build
```

- Regenerate the item models and item definitions into `common/src/generated/resources` (NeoForge datagen; the generated files are committed and shared by both loaders):

```powershell
.\gradlew :neoforge:runData
```

- Launch a dev client:

```powershell
.\gradlew :fabric:runClient
.\gradlew :neoforge:runClient
```
