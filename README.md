# Nova Client

A red-and-black Fabric client foundation for Minecraft 1.21.11.

## Features
- Click GUI with category navigation and module toggles
- Searchable module list
- HUD with watermark, FPS, coordinates, and enabled-module list
- JSON-backed client settings
- Modular architecture for adding features safely

## Build
Requires JDK 21.

```bash
./gradlew build
```

The distributable mod JAR is created in `build/libs/`.

## Development status
This repository contains the initial client foundation. Test against the exact Minecraft/Fabric versions configured in `gradle.properties` before distributing.
