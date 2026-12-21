# Zian Core

Librería común de los mods Zian para **NeoForge 1.21.1** (Java 21). No añade bloques, objetos ni comandos: da a los demás mods Zian lo que hoy cada uno lleva copiado dentro.

[Guía web (ES)](https://ianblk.github.io/Zian-Docs/core/) · [Web guide (EN)](https://ianblk.github.io/Zian-Docs/en/core/)

## Por qué existe

Cinco mods Zian (GTS, Manager, Mobs, RCT y Utilities) llevan dentro su propia copia del driver de SQLite (`org.xerial:sqlite-jdbc`, 11,7 MB). Eso supone unos 47 MB repetidos en descargas y cinco copias del driver cargadas en el servidor.

Con Zian Core el driver viaja **una sola vez**, y cada mod pasa de unos 13-14 MB a menos de 3 MB.

## Qué incluye

| Fase | Contenido | Estado |
|---|---|---|
| 1 | Driver SQLite compartido, con versiones nativas solo para Windows, Linux y macOS (x64 y ARM) | En preparación |
| 2 | Código común que hoy está copiado en varios mods: paleta carbón y oro (`ZianTheme`), pantallas adaptables a la escala (`ResponsiveScreen`), permisos con LuckPerms, guardado atómico con copias y diario durable | Más adelante, poco a poco |

## Lo que NO hace

- **No junta las bases de datos.** Cada mod sigue con su propio archivo y sus propios datos. Así, un fallo o un bloqueo en un mod no afecta al dinero, a los Pokémon ni a los premios de los demás.
- No cambia ningún formato de datos guardados, así que no hace falta migración.

## Instalación

- Va en la carpeta `mods` del **servidor y de los clientes**, junto con los mods Zian que dependan de él. En un mundo individual el servidor local también usa la base de datos.
- Funciona en NeoForge puro y en Youer. No depende de plugins.
- Cada mod Zian declara en su `neoforge.mods.toml` qué versiones de Zian Core acepta. Al actualizar, se actualizan juntos.

## Compatibilidad

| | Versión |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.268 (la de Youer 1.21.1) |
| Java | 21 |

## Desarrollo

- Las reglas de trabajo son las de los demás repos Zian (skill `zian-mods` del zian-toolkit):
  - nunca se toca `main`: una rama y un PR por cambio;
  - commits y PR en español;
  - no se suben jars.
- Las pruebas completas se pasan con el banco de pruebas Zian, en Youer y NeoForge, antes de pedir la fusión.
- Compilar: `./gradlew build` (Windows: `.\gradlew.bat build`) con JDK 21.

## Para desarrolladores de los mods Zian

Sin dependencia de compilación: se pide el driver por reflexión (la firma de `ZianSqlite.driver()` no cambia mientras `API_VERSION` siga en 1).

```java
Driver driver = (Driver) Class.forName("com.zianblk.ziancore.sqlite.ZianSqlite")
    .getMethod("driver").invoke(null);
Connection c = driver.connect("jdbc:sqlite:" + ruta, new Properties());
```

Y en el `neoforge.mods.toml` de cada mod, sin fijar una versión exacta:

```toml
[[dependencies.tu_mod_id]]
modId="ziancore"
type="required"
versionRange="[1.0.0,)"
ordering="NONE"
side="BOTH"
```

## Licencia

MIT, ver [LICENSE](LICENSE). El driver incluido, `sqlite-jdbc` de Xerial, se distribuye bajo la licencia Apache 2.0, y SQLite es de dominio público.
