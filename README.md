# SmeltSoulSand

A Paper plugin that adds a furnace recipe to smelt soul sand into sand.

## Configuration (`config.yml`)

| Option | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `true` | Whether the recipe is registered on startup |
| `experience` | double | `2.0` | Experience awarded per smelted item |
| `cooking-time` | int | `200` | Cooking duration in ticks (20 ticks = 1 second) |

## Commands

| Command | Description | Permission |
|---|---|---|
| `/soulsandsmelting enable` | Register the recipe and save enabled state | `soulsandsmelting.admin` |
| `/soulsandsmelting disable` | Remove the recipe and save disabled state | `soulsandsmelting.admin` |
| `/soulsandsmelting reload` | Reload config from disk and apply changes | `soulsandsmelting.admin` |

## Permissions

| Permission | Default | Description |
|---|---|---|
| `soulsandsmelting.admin` | `op` | Allows using all `/soulsandsmelting` subcommands |
