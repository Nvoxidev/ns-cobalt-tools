package me.nvoxidev.nscobalttools.item;

import me.nvoxidev.nscobalttools.Nscobalttools;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item COBALT_INGOT = registerItem( "cobalt_ingot", new Item(new FabricItemSettings()));
    public static final Item COBALT_ORE = registerItem("cobalt_ore", new Item(new FabricItemSettings()));

    private static void AddItemsToIngredientItemGroup (FabricItemGroupEntries entries) {
        entries.add(COBALT_INGOT);
        entries.add(COBALT_ORE);
    }

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, new Identifier(Nscobalttools.MOD_ID, name), item);
    }


    public static void registerModItems(){
        Nscobalttools.LOGGER.info("Registering items for" + Nscobalttools.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::AddItemsToIngredientItemGroup);

    }
}
