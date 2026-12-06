package com.example.blackking;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item BLUE_GEM = register("blue_gem", new Item.Properties());
    public static final Item CYAN_GEM = register("cyan_gem", new Item.Properties());
    public static final Item PURPLE_GEM = register("purple_gem", new Item.Properties());
    public static final Item SILVER_CROWN = register("silver_crown", new Item.Properties());
    public static final Item KINGS_HOODIE = register("kings_hoodie", new Item.Properties());

    private ModItems() {
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlackkingMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(BLUE_GEM);
            output.accept(CYAN_GEM);
            output.accept(PURPLE_GEM);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            output.accept(SILVER_CROWN);
            output.accept(KINGS_HOODIE);
        });
    }
}
