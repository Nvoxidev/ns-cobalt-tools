package me.nvoxidev.nscobalttools;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Nscobalttools implements ModInitializer {

    public static final Logger LOGGER = LoggerFactory.getLogger("nscobalttools");
    public static final Item COBALTPICKAXE = new Item(new Item.Settings().maxCount(1));
    public static final Item COBALTINGOT = new Item(new Item.Settings().maxCount(64));


    @Override
    public void onInitialize() {

        LOGGER.info("Sweet liberty! Another cobalt mod! We're saved!");
        Registry.register(Registries.ITEM, new Identifier("nscobalttools", "cobalt-pickaxe" ), COBALTPICKAXE);
        Registry.register(Registries.ITEM, new Identifier("nscobalttools", "cobalt-ingot" ), COBALTINGOT);

    }
}
