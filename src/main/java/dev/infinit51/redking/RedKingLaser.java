package dev.infinit51.redking;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RedKingLaser implements ModInitializer {
    public static final String MOD_ID = "red_king_laser";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Red King Laser initialized");
    }
}
