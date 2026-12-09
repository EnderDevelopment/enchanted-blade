# EnchantedBlade - Minecraft Plugin

EnchantedBlade is a lightweight Minecraft plugin for Paper 1.21 servers that gives players a custom special sword with a single command. The plugin spawns a netherite sword named "Special Sword" with custom display name, colored lore text, the unbreakable flag, and a set of powerful enchantments: Sharpness 10, Fire Aspect 2, Looting 3, and Sweeping Edge 3. It also marks the item with a persistent data container tag so the sword can be identified as a plugin-created item. The plugin registers a simple `/sword` command, making it ideal as a reward item, admin tool, or starter example of custom item creation on Bukkit/Paper servers.

## Install

1. Build the plugin with Maven (Java 21 required):
   ```
   mvn clean package
   ```
2. Copy the resulting `target/plugin-1.0.0.jar` into the `plugins` folder of your Paper 1.21 server.
3. Restart the server. The plugin logs "SwordPlugin enabled" on startup.

## Use

1. Join the server as a player (the command does not work from the console).
2. Run `/sword`.
3. You receive the Special Sword directly in your inventory and a confirmation message appears.
4. The sword is unbreakable and comes pre-enchanted, so no further setup is needed.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/96245939-4a23-4e9a-9a32-197c013b4b5f?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=96245939-4a23-4e9a-9a32-197c013b4b5f
