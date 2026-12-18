package com.zianblk.ziancore;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ZianCore.MOD_ID)
public final class ZianCore {
    public static final String MOD_ID = "ziancore";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ZianCore(ModContainer container) {
        LOGGER.info("[ZianCore] loaded, version {}", container.getModInfo().getVersion());
    }
}
