package com.zianblk.ziancore.sqlite;

import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.Driver;
import java.util.Properties;

/**
 * Shared SQLite JDBC driver for the Zian mods.
 *
 * <p>Other mods call this class by reflection, without a compile-time dependency:
 * {@code Class.forName("com.zianblk.ziancore.sqlite.ZianSqlite").getMethod("driver").invoke(null)}.
 * Signatures of the public methods must not change; bump {@link #API_VERSION} for any breaking change.
 */
public final class ZianSqlite {
    public static final int API_VERSION = 1;
    private static final String RESOURCE = "/META-INF/zian-libraries/sqlite-jdbc.jar";
    private static Driver driver;
    private static URLClassLoader privateLoader;

    private ZianSqlite() {}

    /** Returns the SQLite driver (SQLite 3.51.3 or newer); computed once and cached. */
    public static synchronized Driver driver() throws IOException {
        if (driver != null) return driver;
        try {
            Driver found = null;
            try {
                Driver available = (Driver) Class.forName("org.sqlite.JDBC", true, ZianSqlite.class.getClassLoader()).getConstructor().newInstance();
                if (atLeast3_51_3(version(available))) found = available;
            } catch (ClassNotFoundException missing) { /* use the private resource */ }
            if (found == null) found = loadPrivate();
            return driver = found;
        } catch (IOException error) {
            throw error;
        } catch (Exception error) {
            throw new IOException("SQLite driver unavailable", error);
        }
    }

    /** Returns the SQLite engine version, for example {@code 3.53.0}. */
    public static String sqliteVersion() throws IOException {
        try {
            return version(driver());
        } catch (IOException error) {
            throw error;
        } catch (Exception error) {
            throw new IOException("Could not read the SQLite version", error);
        }
    }

    private static String version(Driver d) throws Exception {
        try (Connection c = d.connect("jdbc:sqlite::memory:", new Properties());
             var s = c.createStatement(); var r = s.executeQuery("select sqlite_version()")) {
            r.next();
            return r.getString(1);
        }
    }

    private static boolean atLeast3_51_3(String v) {
        String[] p = v.split("\\.");
        int a = Integer.parseInt(p[0]), b = Integer.parseInt(p[1]), c = Integer.parseInt(p[2]);
        return a > 3 || a == 3 && (b > 51 || b == 51 && c >= 3);
    }

    private static Driver loadPrivate() throws Exception {
        Path jar = Files.createTempFile("ziancore-sqlite-", ".jar");
        try (var source = ZianSqlite.class.getResourceAsStream(RESOURCE)) {
            if (source == null) throw new IOException("Missing bundled SQLite driver in Zian Core");
            Files.copy(source, jar, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException | RuntimeException failed) {
            Files.deleteIfExists(jar);
            throw failed;
        }
        jar.toFile().deleteOnExit();
        URL[] urls = {jar.toUri().toURL()};
        /* The parent sees Minecraft's logging API; the JDBC jar is never a NeoForge module. */
        privateLoader = new URLClassLoader(urls, ZianSqlite.class.getClassLoader());
        if (classPresent("org.sqlite.JDBC")) {
            /* An old provided driver must not shadow our compatible private copy. */
            privateLoader.close();
            privateLoader = new URLClassLoader(urls, ClassLoader.getPlatformClassLoader());
        }
        return (Driver) Class.forName("org.sqlite.JDBC", true, privateLoader).getConstructor().newInstance();
    }

    private static boolean classPresent(String name) {
        try {
            Class.forName(name, false, ZianSqlite.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException missing) {
            return false;
        }
    }
}
