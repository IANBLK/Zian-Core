package com.zianblk.ziancore.smoke;

import com.mojang.logging.LogUtils;
import com.zianblk.ziancore.sqlite.ZianSqlite;
import java.util.Properties;
import net.minecraft.world.level.storage.LevelResource;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.slf4j.Logger;

/** Startup smoke, only registered when ZIANCORE_SMOKE=true. */
public final class ZianCoreSmoke {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static void onStarted(ServerStartedEvent event) {
        try {
            String version = ZianSqlite.sqliteVersion();
            var driver = ZianSqlite.driver();
            var loader = driver.getClass().getClassLoader();
            String loaderName = loader instanceof java.net.URLClassLoader ? loader.toString() : "provided";
            var db = event.getServer().getWorldPath(LevelResource.ROOT).toAbsolutePath().resolve("ziancore-smoke.db");
            int rows;
            try (var c = driver.connect("jdbc:sqlite:" + db, new Properties()); var s = c.createStatement()) {
                s.execute("create table if not exists smoke(id integer primary key autoincrement, at integer not null)");
                s.execute("insert into smoke(at) values(" + System.currentTimeMillis() + ")");
                try (var r = s.executeQuery("select count(*) from smoke")) {
                    r.next();
                    rows = r.getInt(1);
                }
            }
            LOGGER.info("ZIANCORE_SMOKE_PASS version={} rows={} loader={}", version, rows, loaderName);
        } catch (Throwable error) {
            LOGGER.error("ZIANCORE_SMOKE_FAILED {}", String.valueOf(error), error);
        } finally {
            event.getServer().halt(false);
        }
    }

    private ZianCoreSmoke() {}
}
