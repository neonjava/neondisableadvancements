# NeonDisableAdvancements

A Folia and Paper compatible Minecraft plugin that completely silences and disables advancement announcements in chat for all players across all worlds.

## Features
- **Global Suppression**: Ensures advancement announcements are disabled server-wide.
- **Folia & Paper Compatible**: Uses modern Folia-compatible schedulers.
- **Persistent Enforcement**: Run continuous background checks to guarantee the `announceAdvancements` gamerule is set to `false`, even if overridden by other world management plugins like Multiverse on startup or world reload.

## Installation
1. Download or compile the plugin jar.
2. Place the jar in your server's `plugins` folder.
3. Restart the server or load the plugin.

## How it Works
The plugin registers a repeating asynchronous task that checks all loaded worlds and programmatically forces the `announceAdvancements` gamerule to `false`.
