# Changed Rules

A small Minecraft mod with one command. `/changedrules` lists only the game rules that differ from the default, with the current and the default value. Game rules added by other mods are included.

- It only looks. It never changes a rule.
- With cheats on, click a line to put the command that resets the rule into the chat box. Nothing is sent until you press Enter.
- On a server only the server needs it, and it is for operators (permission level 2). In single player it also works with cheats off.

| Minecraft | Fabric | NeoForge | Forge |
|---|---|---|---|
| 1.20.1 | Yes | - | Yes |
| 1.21.1, 1.21.11 | Yes | Yes | Yes |
| 26.1.2, 26.2, 26.3, 26.4.1 | Yes | Yes | Yes |

## Build

Java 25 is needed to run Gradle.

```
gradlew build -Ptargets=fabric-1.21.1,neoforge-26.4.1
```

The jars are in `targets/<loader>-<version>/build/libs`. `gradlew gameCheck -Ptargets=fabric-1.21.1` starts a test server and checks the command in the game.

The source is written for 1.21.1. For other versions `gradle/common.gradle` copies it, keeps the `//#if` blocks for that version and applies the renames in `gradle/ports.gradle`.

## License

[MIT](LICENSE). You may use the mod in any modpack.
