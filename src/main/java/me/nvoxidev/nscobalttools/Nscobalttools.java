package me.nvoxidev.nscobalttools;

import me.nvoxidev.nscobalttools.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Nscobalttools implements ModInitializer {

    public static final String MOD_ID = "nscobalttools";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        ModItems.registerModItems();

        LOGGER.info("Sweet liberty! Another cobalt mod! We're saved!");



    }
}
