# Zian Core

Shared library for the Zian mods (GTS, Manager, Mobs, RCT and Utilities). It adds no blocks, items, commands or permissions. / Librería común de los mods Zian. No añade bloques, objetos, comandos ni permisos.

## 📖 Guide / Guía

**Full guide:** [English](https://ianblk.github.io/Zian-Docs/en/core/) · [Español](https://ianblk.github.io/Zian-Docs/core/)

All Zian mods: [ianblk.github.io/Zian-Docs/en](https://ianblk.github.io/Zian-Docs/en/) · [ianblk.github.io/Zian-Docs](https://ianblk.github.io/Zian-Docs/)

## What it does

- Bundles **one** SQLite driver (`sqlite-jdbc`) for all Zian mods, instead of every mod carrying its own 11.7 MB copy. Each mod gets smaller and the server loads a single driver.
- Only the native libraries for Windows, Linux (glibc and musl) and macOS (x86_64 and ARM64) are included.
- Works on plain NeoForge and on Youer. It does not depend on any plugin.
- It does not merge databases: every mod keeps its own file and its own data, and no saved data format changes. SQLite storage stays optional in each mod (`/zianstorage`).

## Installation

Put it in the `mods` folder of the **server and the clients**, together with the Zian mods that require it (GTS, Manager, Mobs, RCT and Utilities; Zian GUI does not need it). Update it together with them.

| | Version |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.268 (21.1.267 or newer in 21.1) |
| Java | 21 |

## Español

- Lleva **una sola copia** del controlador de SQLite para todos los mods Zian, en vez de una copia de 11,7 MB en cada uno. Cada mod pesa menos y el servidor carga un solo controlador.
- Funciona en NeoForge y en Youer, sin plugins. No mezcla bases de datos ni cambia el formato de los datos guardados.
- Ponlo en la carpeta `mods` del **servidor y de los clientes**, junto con GTS, Manager, Mobs, RCT y Utilities (Zian GUI no lo necesita), y actualízalo con ellos.
- **Guía completa:** [ianblk.github.io/Zian-Docs/core](https://ianblk.github.io/Zian-Docs/core/)

## License

MIT. Bundles sqlite-jdbc by Xerial (Apache License 2.0) and SQLite (public domain).

Source and issues: https://github.com/IANBLK/Zian-Core
