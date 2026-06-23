package me.nvoxidev.nscobalttools;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Nscobalttools implements ModInitializer {

    public static final Logger LOGGER = LoggerFactory.getLogger("nscobalttools");

    @Override
    public void onInitialize() {

        LOGGER.info("Sweet liberty! Another cobalt mod! We're saved!");

    }
}
