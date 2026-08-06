# NeonDisableAdvancements

A lightweight Paper/Spigot Minecraft plugin that automatically disables advancement chat broadcast announcements natively using Minecraft GameRules across all loaded worlds.

## 🌟 Features

- 🚫 **Disable Advancement Chat Messages**: Prevents player achievement/advancement pop-ups from cluttering server global chat.
- ⚡ **Native GameRule Enforcement**: Enforces `announceAdvancements = false` natively across all loaded worlds upon server startup and world loading.
- 🪶 **Ultra Lightweight**: Zero performance overhead and no background tasks.

---

## 🛠️ Installation

1. Download `NeonDisableAdvancements.jar`.
2. Drop it into your server's `plugins/` directory.
3. Restart or reload your server.

---

## 📦 Building from Source

Requirements: **JDK 21** & **Maven**.

```bash
git clone https://github.com/neonjava/neondisableadvancements.git
cd neondisableadvancements
mvn clean package
```

The output `.jar` file will be generated in `target/`.

---

## 📜 License

Distributed under the MIT License.
