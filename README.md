# Ultimate Vehicles

A Fabric mod project for Minecraft **26.3**. The goal is to build a large vehicle
collection with custom models, vehicle-specific controls, driving/flying/boating
physics, fuel, damage, storage, sounds, lights, and menus.

## Project target

- Minecraft: `26.3`
- Java: `25`
- Fabric Loader: `0.20.1`
- Fabric Loom: `1.19-SNAPSHOT`
- Fabric API: `0.167.0+26.3`
- Gradle (CI): `9.7.1`

Check the [Fabric Develop page](https://fabricmc.net/develop/) before updating
toolchain versions.

## Current milestone: project foundation

This initial commit contains:

- Fabric mod entrypoint and metadata
- Vehicle category and definition data structures
- Starter design catalog (not yet spawnable)
- GitHub Actions build workflow

**Important:** This is the project foundation, not the finished vehicle mod.
Vehicles are not yet spawnable and the custom 3D models, physics, menus, sounds,
and animations are future milestones.

## Build

Install JDK 25 and Gradle 9.7.1, then run:

```bash
gradle build
```

The mod JAR will be created in `build/libs/`.

## GitHub setup

1. Create a new public or private repository named `UltimateVehicles`.
2. Upload the contents of this folder to the repository root.
3. Push to the default branch.
4. Open the **Actions** tab. The workflow builds the mod on each push and pull request.
5. Download the `ultimatevehicles-build` artifact from a successful workflow run.

## Planned milestones

1. Vehicle entity framework and server-authoritative movement.
2. First drivable car with a custom model and dashboard.
3. Boat movement and water handling.
4. Aircraft and helicopter flight controls.
5. Vehicle-specific screens, fuel, damage, storage, and lights.
6. Model/texture/animation pipeline and expanded vehicle roster.

Use original or properly licensed vehicle designs, names, and textures. Real-world-inspired
vehicles can be created without copying protected manufacturer logos or branding.
