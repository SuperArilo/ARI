<p align="center">
  <img src="images/icon.png" alt="ARI" width="128">
</p>

# Ari - 基于现代化 Minecraft 服务器插件 (正在持续更新中)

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

✨ 一个高度兼容的Minecraft插件，完美支持 **PaperMC** 和 **Folia** 核心，兼容 1.21+  
📦 提供家园传送、地标系统、玩家交互等核心功能 + 实用游戏工具
## ✨ 核心特性
| 功能            | 描述                                               |
|-----------------|----------------------------------------------------|
| ✅ **双核兼容** | 同时支持 PaperMC 和 Folia 服务端核心               |
| 🗺️ **GUI 系统** | 全功能可视化界面，支持自定义物品图标/名称/排序权重 |
| 💾 **多存储**   | 支持 SQLite 和 MySQL 数据库存储                    |
| ⚙️ **深度定制** | 所有功能均可通过配置文件高度自定义                 |
## 🚀 功能列表
| 功能                            | 描述                                                                         |
|---------------------------------|------------------------------------------------------------------------------|
| 🏠 `Home`                       | 多家园系统 + GUI管理，支持图标/名称/权重自定义 `/home`                       |
| 🗺️ `Warp`                       | 地标系统 + GUI管理，支持传送权限/经济消耗/图标定制 `/warp`                   |
| ↩️`Back`                         | 传送点或死亡位置返回 `/back`                                                 |
| 📡 `Tpa`                        | 玩家间传送请求 `/tpa`                                                        |
| 🧭 `Spawn`                      | 世界出生点传送 `/spawn`                                                      |
| 🎲 `Rtp`                        | 随机安全传送 `/rtp`                                                          |
| ⏳ `时间控制`                   | 实时调整游戏时间流速 `/time <period>`                                        |
| 🌙 `夜晚加速`                   | 多人睡眠加速跳夜                                                             |
| 📋 `Tab自定义`                  | 完全自定义玩家Tab列表显示格式                                                |
| 📃 `白名单功能(Zako)`           | 自定义服务器玩家的管理方式 `/zako <function>`                                |
| 👓️ `物品属性修改`               | 可快捷修改物品名称和lore属性 `/itemname` `/itemlore`                         |
| 📺 `展示物品到聊天栏`           | 可将自己手中的物品展示到聊天栏 `/itemshow`                                   |
| 🪑 `Sit`                        | 可在指定的楼梯或者半砖上坐下                                                 |
| 👨‍🦽 `Player Sit`                 | 玩家之间可相互骑乘                                                           |
| 💥 `防爆保护`                   | 防止服务器被熊。可自定义配置                                                 |
| 🍞 `快速收获农作物`             | 副手拿种子，主手锄头右键收获更快！                                           |
| 💀 `玩家自定义死亡信息显示`     | 可配置游戏中玩家自定义死亡信息                                               |
| 🧡 `实体血条显示`               | 玩家攻击可受伤的实体将会显示实体对应的血量                                   |
| 📕 `附魔指令`                   | 可通过指令快速对手中的物品进行附魔                                           |
| 🧰 `快捷末影箱`                 | 通过指令打开自己或其他玩家的的随身末影箱 `/enderchest <player_name>`         |
| 🛍️ `背包检查编辑`               | 可检查编辑指定玩家(或离线)的背包 `/inv <player_name>`                        |
| 🛠️ `服务器维护模式`             | 启动服务器维护模式 `/maintenance`                                            |
| 🚵🏻‍♀️ `AFK 模式`                   | 开启自己或指定玩家的 AFK 模式 `/AFK <player_name>`                           |
| 🫥 `全局隐身`                   | 开启全局隐身模式来观察服务器里的玩家 `/vanish`                               |
| 👻 `自定义玩家的前后缀名称展示` | `/nick` 指令再配合 `PlaceholderAPI` 占位符来自定义展示自定义玩家的前后缀名称 |
| 🤐 `禁言系统`                   | 按时长禁言玩家并拦截其聊天发言，支持管理员广播与到期自动解除 `/ari mute`     |
| 📍 `坐标查询`                   | 显示当前位置的坐标、维度与群系 `/coord`                                     |
| 💰 `经济`                       | 查看账户余额与玩家间转账 `/bal` `/pay`                                     |
## 🗯️ 权限列表
| 功能                            | 描述                               |
|---------------------------------|------------------------------------|
| `ari.command.home`              | 打开自己的家列表                   |
| `ari.command.sethome`           | 设置家位置                         |
| `ari.command.warp`              | 打开服务器公共传送点               |
| `ari.command.setwarp`           | 设置公共传送点                     |
| `ari.command.back`              | 返回上一次传送位置                 |
| `ari.command.tpa`               | 传送到其他玩家                     |
| `ari.command.tpahere`           | 请求其他玩家传送到自己             |
| `ari.command.tpaaccept`         | 接受传送请求                       |
| `ari.command.tparefuse`         | 拒绝传送请求                       |
| `ari.command.spawn`             | 传送至出生点                       |
| `ari.command.setspawn`          | 设置出生点                         |
| `ari.command.rtp`               | 随机传送                           |
| `ari.command.time`              | 控制时间流逝                       |
| `ari.command.itemname`          | 修改物品名称                       |
| `ari.command.itemlore`          | 修改物品描述                       |
| `ari.command.itemshow`          | 展示物品                           |
| `ari.command.zako`              | 服务器玩家设置                     |
| `ari.command.enchant`           | 使用自定义附魔                     |
| `ari.command.enderchest`        | 快捷打开自己的末影箱               |
| `ari.command.enderchest.player` | 打开指定玩家的末影箱               |
| `ari.command.inv`               | 可查看和编辑指定玩家的背包         |
| `ari.command.afk`               | 玩家可自己开启 AFK 模式            |
| `ari.command.afk.player`        | 开启指定玩家的 AFK 模式            |
| `ari.command.vanish`            | 开启全局隐身模式                   |
| `ari.command.reload`            | 重载插件配置                       |
| `ari.command.maintenance`       | 启动服务器维护模式                 |
| `ari.command.nick`              | 设置指定玩家昵称的前后缀           |
| `ari.command.tp`                | 使用插件来进行指定玩家传送         |
| `ari.command.gamemode`          | 使用插件来指定调整自己的游戏模式   |
| `ari.command.coord`             | 查看当前坐标信息                   |
| `ari.command.bal`               | 查看账户余额                       |
| `ari.command.pay`               | 向其他玩家转账                     |
| `ari.command.rank.money`        | 查看金钱排行榜                     |
| `ari.count.home.<数量>`         | 设置玩家可拥有的最大家数量限制     |
| `ari.count.warp.<数量>`         | 指定玩家可添加地标的最大数量       |
| `ari.keep-inventory`            | 玩家死亡时保留背包内的物品         |
| `ari.keep-experience`           | 玩家死亡时保留经验值和等级         |
| `ari.cooldown.<传送类型>`       | 指定某种传送类型没有CD时间         |
| `ari.totem.inventory-trigger`   | 可将不死图腾放在背包里直接使用     |
| `ari.skip-command-cooldown`     | 可跳过指令冷却时间限制             |
| `ari.pass-spam`                 | 为指定玩家跳过滥发消息被踢出服务器 |
| `ari.pass-afk`                  | 可将指定玩家或组永不处于 AFK 模式  |
| `ari.command.mute`              | 使用禁言管理指令（添加/解除）     |
| `ari.command.mute.list`         | 查看禁言列表                       |
| `ari.mute.bypass`               | 跳过禁言限制，可正常发言           |

## 🕮 Placeholder 变量列表

| 功能                       | 描述             |
|----------------------------|------------------|
| `%ari_player_name_prefix%` | 自定义玩家的前缀 |
| `%ari_player_name_suffix%` | 自定义玩家的后缀 |

## 🛠️ 安装指南

### 环境要求
- PaperMC 或 Folia 1.21+ 服务器核心
- Java 21 或更高版本
- [Vault](https://github.com/MilkBowl/Vault) 前置插件
- [ARILIB](https://github.com/SuperArilo/ARILIB) 前置插件

### 安装步骤
1. 将插件和前置Lib放入 `plugins/` 目录
2. 重启服务器

## 🌲 bStats 统计

![Plugin Metrics](https://bstats.org/signatures/bukkit/Ari.svg)
