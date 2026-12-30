<p align="center">
  <img src="images/icon.png" alt="ARI" width="128">
</p>

# Ari - A Modern Minecraft Server Plugin (Actively Updated)

<div style="display: flex; flex-direction: column;align-items: center;">

[![License: MITNC-1.0](https://img.shields.io/badge/License-MITNC--1.0-red.svg)](https://github.com/the-shop/mitnc/blob/main/LICENSE)
[![Java](https://img.shields.io/badge/Java-21%2B-lightgrey?logo=java)](https://adoptium.net/)
[![Folia](https://img.shields.io/badge/Folia-1.21%2B-cyan)](https://papermc.io/software/folia/)
[![PaperMC](https://img.shields.io/badge/PaperMC-1.21%2B-cyan)](https://papermc.io/software/paper/)

[![ARI](https://img.shields.io/github/v/release/SuperArilo/ARI?label=ARI&color=brightgreen)](https://github.com/SuperArilo/ARI/releases)
[![Modrinth](https://img.shields.io/modrinth/v/419W7Z8B?label=Modrinth&color=brightgreen)](https://modrinth.com/mod/ari)
[![ARILIB](https://img.shields.io/github/v/release/SuperArilo/ARILIB?label=ARILIB&color=brightgreen)](https://github.com/SuperArilo/ARILIB/releases)
[![Modrinth](https://img.shields.io/modrinth/v/Y80qG4r9?label=Modrinth&color=brightgreen)](https://modrinth.com/mod/arilib)

[![Vault](https://img.shields.io/badge/Vault-Required-orange)](https://github.com/MilkBowl/Vault)
[![ARILIB](https://img.shields.io/badge/ARILIB-Required-orange)](https://github.com/SuperArilo/ARILIB)
</div>

🌐 Language: [English](README.MD) | [中文](README_CN.MD)

✨ A highly compatible Minecraft plugin that works flawlessly on both **PaperMC** and **Folia** server cores, compatible with 1.21+  
📦 Provides core features such as home teleportation, landmark systems and player interaction, plus a collection of practical gameplay tools

## ✨ Core Features
| Feature                     | Description                                                  |
|-----------------------------|--------------------------------------------------------------|
| ✅ **Dual-Core Compatibility** | Supports both PaperMC and Folia server cores                 |
| 🗺️ **GUI System**           | Full-featured visual interfaces with customizable item icons / names / sort weights |
| 💾 **Multiple Storage**     | Supports both SQLite and MySQL database storage              |
| ⚙️ **Deep Customization**   | Every feature can be highly customized through configuration files |

## 🚀 Feature List
| Feature                           | Description                                                                       |
|-----------------------------------|-----------------------------------------------------------------------------------|
| 🏠 `Home`                         | Multi-home system with GUI management; supports custom icons / names / sort weights `/home` |
| 🗺️ `Warp`                         | Server landmark (warp) system with GUI management; supports teleport permissions / economy costs / icon customization `/warp` |
| ↩️ `Back`                         | Returns to your previous teleport destination or death location `/back`           |
| 📡 `Tpa`                          | Player-to-player teleport requests `/tpa`                                         |
| 🧭 `Spawn`                        | Teleports to the world spawn point `/spawn`                                       |
| 🎲 `Rtp`                          | Random safe teleportation `/rtp`                                                  |
| ⏳ `Time Control`                 | Adjusts the game time flow rate in real time `/time <period>`                      |
| 🌙 `Night Acceleration`           | Multi-player sleep accelerates skipping the night                                 |
| 📋 `Tab Customization`            | Fully customizable player list (tab) display format                               |
| 📃 `Whitelist (Zako)`             | Customizable management of server players `/zako <function>`                       |
| 👓️ `Item Attribute Editing`      | Quickly modifies item names and lore attributes `/itemname` `/itemlore`            |
| 📺 `Item Show in Chat`            | Displays the item held in your hand in chat `/itemshow`                           |
| 🪑 `Sit`                          | Sit on designated stairs or slabs                                                 |
| 👨‍🦽 `Player Sit`                  | Players can ride on each other                                                    |
| 💥 `Explosion Protection`         | Protects the server from griefing; fully configurable                             |
| 🍞 `Fast Crop Harvesting`         | Hold seeds in the off-hand and a hoe in the main hand, then right-click to harvest crops faster! |
| 💀 `Custom Death Messages`        | Configurable custom death messages for players                                    |
| 🧡 `Entity Health Bar`            | Damageable entities display their health bar when attacked by players             |
| 📕 `Enchant Command`              | Quickly applies enchantments to the item in hand via command                      |
| 🧰 `Quick Ender Chest`            | Opens your own or another player's ender chest via command `/enderchest <player_name>` |
| 🛍️ `Inventory Check & Edit`      | Inspects and edits the inventory of a specified (including offline) player `/inv <player_name>` |
| 🛠️ `Server Maintenance Mode`     | Starts server maintenance mode `/maintenance`                                     |
| 🚵🏻‍♀️ `AFK Mode`                  | Enables AFK mode for yourself or a specified player `/afk <player_name>`          |
| 🫥 `Global Vanish`                | Enables global vanish mode to observe players on the server `/vanish`             |
| 👻 `Custom Player Prefix / Suffix`| Use the `/nick` command together with `PlaceholderAPI` placeholders to display custom player prefixes and suffixes |
| 🤐 `Mute System`                  | Mutes players for a set duration and intercepts their chat messages; supports admin broadcast and automatic expiration `/ari mute` |
| 📍 `Coordinate Viewer`            | Displays your current coordinates, dimension and biome `/coord`            |
| 💰 `Economy`                      | Check account balance and transfer money between players `/bal` `/pay`     |

## 🗯️ Permission List
| Permission                        | Description                                      |
|-----------------------------------|--------------------------------------------------|
| `ari.command.home`                | Opens your own home list                         |
| `ari.command.sethome`             | Sets a home location                             |
| `ari.command.warp`                | Opens the server's public warp list              |
| `ari.command.setwarp`             | Sets a public warp point                         |
| `ari.command.back`                | Returns to the last teleport location            |
| `ari.command.tpa`                 | Teleports to other players                       |
| `ari.command.tpahere`             | Requests other players to teleport to you        |
| `ari.command.tpaaccept`           | Accepts a teleport request                       |
| `ari.command.tparefuse`           | Refuses a teleport request                       |
| `ari.command.spawn`               | Teleports to the spawn point                     |
| `ari.command.setspawn`            | Sets the spawn point                             |
| `ari.command.rtp`                 | Random teleportation                             |
| `ari.command.time`                | Controls the flow of time                        |
| `ari.command.itemname`            | Modifies item names                              |
| `ari.command.itemlore`            | Modifies item lore                               |
| `ari.command.itemshow`            | Displays items in chat                           |
| `ari.command.zako`                | Server player settings                           |
| `ari.command.enchant`             | Applies custom enchantments                      |
| `ari.command.enderchest`          | Quickly opens your own ender chest               |
| `ari.command.enderchest.player`   | Opens a specified player's ender chest           |
| `ari.command.inv`                 | Views and edits a specified player's inventory   |
| `ari.command.afk`                 | Players can enable AFK mode for themselves       |
| `ari.command.afk.player`          | Enables AFK mode for a specified player          |
| `ari.command.vanish`              | Enables global vanish mode                       |
| `ari.command.reload`              | Reloads plugin configuration                     |
| `ari.command.maintenance`         | Starts server maintenance mode                   |
| `ari.command.nick`                | Sets the prefix / suffix of a specified player's nickname |
| `ari.command.tp`                  | Teleports to a specified player using the plugin |
| `ari.command.gamemode`            | Adjusts your own game mode using the plugin      |
| `ari.command.coord`               | Views current coordinate information             |
| `ari.command.bal`                 | Views account balance                            |
| `ari.command.pay`                 | Transfers money to another player                |
| `ari.command.rank.money`          | Views the money ranking                          |
| `ari.count.home.<count>`          | Sets the maximum number of homes a player can own |
| `ari.count.warp.<count>`          | Sets the maximum number of warps a player can add |
| `ari.keep-inventory`              | Keeps inventory items upon death                 |
| `ari.keep-experience`             | Keeps experience and levels upon death           |
| `ari.cooldown.<teleport_type>`    | Bypasses the cooldown for the specified teleport type |
| `ari.totem.inventory-trigger`     | Uses a Totem of Undying directly from the inventory |
| `ari.skip-command-cooldown`       | Skips command cooldown limits                    |
| `ari.pass-spam`                   | Bypasses message-spam kicks for specified players |
| `ari.pass-afk`                    | Specified players or groups never enter AFK mode |
| `ari.command.mute`                | Uses mute management commands (add / remove)     |
| `ari.command.mute.list`           | Views the mute list                              |
| `ari.mute.bypass`                 | Bypasses mute restrictions and speaks normally   |

## 🕮 Placeholder Variable List

| Variable                     | Description              |
|------------------------------|--------------------------|
| `%ari_player_name_prefix%`   | Custom player prefix     |
| `%ari_player_name_suffix%`   | Custom player suffix     |

## 🛠️ Installation Guide

### Requirements
- PaperMC or Folia 1.21+ server core
- Java 21 or higher
- [Vault](https://github.com/MilkBowl/Vault) prerequisite plugin
- [ARILIB](https://github.com/SuperArilo/ARILIB) prerequisite plugin

### Installation Steps
1. Place the plugin and the prerequisite library into the `plugins/` directory
2. Restart the server

## 🌲 bStats Metrics

![Plugin Metrics](https://bstats.org/signatures/bukkit/Ari.svg)