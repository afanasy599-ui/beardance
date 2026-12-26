# BearDance 0.1.0

Client-side Minecraft Java mod for **Fabric 1.21.11**. It applies a looping bear-inspired dance to the local player's rendered model only.

## Controls

- Press **G** to start the dance.
- Press **G** again to stop.

The animation is applied in the client renderer after vanilla player-model angles are calculated. The mod does not send dance packets or change player movement, position, hitbox, or server state. Other players do not receive this animation from this mod.

## Requirements

- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18.1 or newer
- Fabric API for 1.21.11
- Java 21 (for building)

## Build

On Windows, install JDK 21 and Gradle 8.14 or newer, open this folder in IntelliJ IDEA, then run:

```powershell
gradle build
```

The output JAR will be in `build/libs/`. A GitHub Actions workflow is included and will also build the project after you push it.

## GitHub

Create an empty GitHub repository named `BearDance`, then upload the contents of this folder (not the ZIP itself). Keep `src`, `build.gradle`, `settings.gradle`, and `gradle.properties` at the repository root.

## Notes

This is the first prototype. It recreates the broad pose and rhythm visible in the supplied clip (arms held across the front, side sway, alternating leg kicks); it is not a frame-perfect copy of the original character animation. Fine timing and limb angles can be tuned after an in-game test.

## License

MIT. See `LICENSE`.
