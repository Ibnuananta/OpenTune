# GlassMorPrism Design System

GlassMorPrism is OpenTune's visual language: glassmorphism + prism glow + modern music UI.

## Visual Principles

- Dark first
- Transparent glass cards
- Prism gradients
- Soft blur and glow
- Rounded corners
- Clean typography
- Minimal clutter

## Core Colors

| Token | Hex | Use |
| --- | --- | --- |
| Night | `#070713` | Background |
| Prism Purple | `#7C3AED` | Glow / secondary accent |
| Prism Cyan | `#06B6D4` | Primary accent |
| Prism Pink | `#EC4899` | Highlight accent |

## Components

### PrismBackground

Creates the dark base and glowing blurred orbs.

### GlassCard

Main container style for track rows, search box, mini-player, and panels.

### MiniPlayer

Floating bottom player with track info and play button.

## UI Rules

- Use `GlassCard` for foreground surfaces.
- Keep text readable on transparent backgrounds.
- Avoid too many glow effects on the same screen.
- Use rounded corners between `16dp` and `32dp`.
- Keep music controls large enough for touch.
