# Beta Player List Bukkit Plugin (b1.7.3)

Bukkit companion plugin for the [Beta Player List](https://github.com/i-is-evil-duck/b1.7.3-player-list) Babric client mod.

## What it does
- Listens for `/list`
- Sends a clean, parseable line to the requesting player: `[BPL] Players(n): name1, name2, ...`
- Cancels the default `/list` output to avoid duplicate chat lines

This makes the client mod's Tab player list reliably show all online players.

## Fallback behavior
The client mod also works **without this plugin** by sending `/list` itself and hiding/parsing the normal response (when the server allows `/list`). This plugin is optional but recommended for deterministic output.

## Build

This project targets legacy Bukkit/CraftBukkit beta 1.7.3.

1. Put a b1.7.3 `craftbukkit.jar` in `lib/craftbukkit.jar` (not included in this repo)
2. Compile:

```bash
mkdir -p build/classes
javac --release 8 -classpath lib/craftbukkit.jar -d build/classes src/main/java/com/rigumi/playerlistbukkit/BetaPlayerListPlugin.java
cp src/main/resources/plugin.yml build/classes/
mkdir -p build/libs
jar cf build/libs/beta-player-list-bukkit-1.0.0.jar -C build/classes .
```

## Install
Drop `beta-player-list-bukkit-1.0.0.jar` into your Bukkit b1.7.3 server `plugins/` folder.
