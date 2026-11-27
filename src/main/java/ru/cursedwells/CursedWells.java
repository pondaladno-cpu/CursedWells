
package ru.cursedwells;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CursedWells implements ModInitializer {

    public static final String MOD_ID = "cursed-wells";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModFeatures.initialize();
        ModWorldGen.initialize();

        LOGGER.info("CursedWells has awakened...");
    }
}
