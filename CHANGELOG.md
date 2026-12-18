# Changelog

## 1.0.0

- First release: one bundled SQLite driver (sqlite-jdbc 3.53.4.0) shared by the Zian mods through `ZianSqlite.driver()`.
- Natives trimmed to Windows, Linux, Linux-Musl and macOS (x86_64 and aarch64): about 5 MB instead of 11.7 MB.
- Private resource, never a JarJar/JPMS module, so it coexists with the SQLite driver Bukkit ships on Youer.
