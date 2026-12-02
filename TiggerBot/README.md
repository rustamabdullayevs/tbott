# TiggerBot (Fabric 1.21.11)

A client-side helper for a local single-player world.

## Features
- Press **0** to turn the mod on or off.
- When enabled, it attacks the entity under the crosshair if it is a **Zombie** or **Player**.
- Maximum target distance: 5 blocks.
- Includes a short delay between attack attempts.

## Build
Requires Java 21 and a Gradle version supported by Fabric Loom 1.14. Open this folder as a Gradle project in IntelliJ IDEA, or run:

```bash
gradle build
```

The mod JAR will be created in `build/libs/`.

## Install
1. Install Fabric Loader for Minecraft 1.21.11.
2. Install Fabric API for Minecraft 1.21.11.
3. Copy the built `tiggerbot-1.0.0.jar` into your `.minecraft/mods` folder.
4. Launch the Fabric profile and press **0** in a world.

Note: A normal single-player world has no other player entities, so the Player target option only applies if a player entity is present in the local world.
