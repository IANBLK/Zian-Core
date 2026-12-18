package com.zianblk.ziancore.sqlite;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;
import java.util.zip.ZipInputStream;
import org.junit.jupiter.api.Test;

class ZianSqliteTest {
    @Test
    void driverWorksInMemory() throws Exception {
        try (var c = ZianSqlite.driver().connect("jdbc:sqlite::memory:", new Properties()); var s = c.createStatement()) {
            s.execute("create table t(id integer primary key, v text)");
            s.execute("insert into t(v) values('hola')");
            try (var r = s.executeQuery("select v from t")) {
                assertTrue(r.next());
                assertEquals("hola", r.getString(1));
            }
        }
    }

    @Test
    void versionStartsWith3() throws Exception {
        assertTrue(ZianSqlite.sqliteVersion().startsWith("3."));
    }

    @Test
    void onlyAllowedNativesAreBundled() throws Exception {
        Set<String> found = new TreeSet<>();
        boolean license = false;
        try (var in = ZianSqlite.class.getResourceAsStream("/META-INF/zian-libraries/sqlite-jdbc.jar");
             var zip = new ZipInputStream(in)) {
            for (var e = zip.getNextEntry(); e != null; e = zip.getNextEntry()) {
                String n = e.getName();
                license |= n.equals("META-INF/maven/org.xerial/sqlite-jdbc/LICENSE");
                if (n.startsWith("org/sqlite/native/") && !e.isDirectory()) {
                    String[] p = n.split("/");
                    found.add(p[3] + "/" + p[4]);
                }
            }
        }
        assertEquals(new TreeSet<>(Set.of("Windows/x86_64", "Windows/aarch64", "Linux/x86_64", "Linux/aarch64",
            "Linux-Musl/x86_64", "Linux-Musl/aarch64", "Mac/x86_64", "Mac/aarch64")), found);
        org.junit.jupiter.api.Assertions.assertTrue(license, "the Apache 2.0 license of sqlite-jdbc must stay in the trimmed jar");
    }
}
