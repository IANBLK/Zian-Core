# Zian Core

Shared library for the Zian mods (GTS, Manager, Mobs, RCT, Utilities). It adds no blocks, items or commands.

## What it does

- Bundles **one** SQLite driver for all Zian mods, instead of every mod carrying its own 11.7 MB copy. Each mod gets smaller and the server loads a single driver.
- Only the native libraries for Windows, Linux (glibc and musl) and macOS (x86_64 and ARM64) are included.
- Works on plain NeoForge and on Youer. It does not depend on any plugin.
- It does not merge databases: every mod keeps its own file and its own data, and no saved data format changes.

## Installation

Put it in the `mods` folder of the **server and the clients**, together with the Zian mods that require it. Update it together with them.

| | Version |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.267 or newer in 21.1 |
| Java | 21 |

## License

MIT. Bundles sqlite-jdbc by Xerial (Apache License 2.0) and SQLite (public domain).

Source and issues: https://github.com/IANBLK/Zian-Core
