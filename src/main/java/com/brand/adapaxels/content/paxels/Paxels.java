package com.brand.adapaxels.content.paxels;


import com.brand.adapaxels.content.AdaPaxelsIds;
import com.brand.adapaxels.content.AdaPaxelsItemGroup;
import com.brand.adapaxels.tags.APBlockTags;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Paxels {

    public static final List<Item> items = new ArrayList<>();
    public static Item WOOD = register(AdaPaxelsIds.WOODEN_PAXEL, paxel(new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE), PaxelsMaterials.WOOD, 1.0F, -2.8F));
    public static Item STONE = register(AdaPaxelsIds.STONE_PAXEL, paxel(PaxelsMaterials.STONE, 1.0F, -2.8F));
    public static Item COPPER = register(AdaPaxelsIds.COPPER_PAXEL, paxel(PaxelsMaterials.COPPER, 1, -2.8f));
    public static Item IRON = register(AdaPaxelsIds.IRON_PAXEL, paxel(PaxelsMaterials.IRON, 1, -2.8f));
    public static Item GOLDEN = register(AdaPaxelsIds.GOLDEN_PAXEL, paxel(PaxelsMaterials.GOLD, 1, -2.8f));
    public static Item DIAMOND = register(AdaPaxelsIds.DIAMOND_PAXEL, paxel(PaxelsMaterials.DIAMOND, 1, -2.8f));
    public static Item NETHERITE = register(AdaPaxelsIds.NETHERITE_PAXEL, paxel(new Item.Properties().fireResistant(), PaxelsMaterials.NETHERITE, 1, -2.8f));
    public static Item VIBRANIUM;
    public static Item ADAMANTIUM;
    public static Item NETHER_BRICK;
    public static Item BRONZE;
    public static Item RUBY;
    public static Item SAPPHIRE;
    public static Item PERIDOT;
    public static Item ENDERITE;
    public static Item DRAGON;
    public static Item ROSE_GOLD;

    public static void init() {

        // Adabranium https://www.curseforge.com/minecraft/mc-mods/adabranium - 26.1
        if (isModLoaded("adabranium")) {
            VIBRANIUM = register(AdaPaxelsIds.VIBRANIUM_PAXEL, paxel(PaxelsMaterials.VIBRANIUM, 1, -2.8f));
            ADAMANTIUM = register(AdaPaxelsIds.ADAMANTIUM_PAXEL, paxel(PaxelsMaterials.ADAMANTIUM, 1, -2.8f));
            NETHER_BRICK = register(AdaPaxelsIds.NETHER_PAXEL, paxel(new Item.Properties().fireResistant(), PaxelsMaterials.NETHER_BRICK, 1, -2.8f));
        }

        // Tech Reborn https://www.curseforge.com/minecraft/mc-mods/techreborn - 26.4
        if (isModLoaded("techreborn")) {
            BRONZE = register(AdaPaxelsIds.BRONZE_PAXEL, paxel(PaxelsMaterials.BRONZE, -2, -2.8f));
            RUBY = register(AdaPaxelsIds.RUBY_PAXEL, paxel(PaxelsMaterials.RUBY, -2, -2.8f));
            SAPPHIRE = register(AdaPaxelsIds.SAPPHIRE_PAXEL, paxel(PaxelsMaterials.SAPPHIRE, -2, -2.8f));
            PERIDOT = register(AdaPaxelsIds.PERIDOT_PAXEL, paxel(PaxelsMaterials.PERIDOT, -2, -2.8f));
        }

        // Enderite Mod https://www.curseforge.com/minecraft/mc-mods/enderite-mod-for-fabric - 26.3
        if (isModLoaded("enderitemod")) {
            ENDERITE = register(AdaPaxelsIds.ENDERITE_PAXEL, paxel(new Item.Properties().fireResistant(), PaxelsMaterials.ENDERITE, 1, -2.8f));
        }

        // DragonLoot https://www.curseforge.com/minecraft/mc-mods/dragonloot - 26.3
        if (isModLoaded("dragonloot")) {
            DRAGON = register(AdaPaxelsIds.DRAGON_PAXEL, paxel(new Item.Properties().fireResistant(), PaxelsMaterials.DRAGON, 1, -2.8f));
        }
        // Additional Additions https://modrinth.com/mod/addadd - 26.3
        if (isModLoaded("additionaladditions")) {
            ROSE_GOLD = register(AdaPaxelsIds.ROSE_GOLD_PAXEL, paxel(PaxelsMaterials.ROSE_GOLD, 1, -2.8f));
        }

        CreativeModeTabEvents.modifyOutputEvent(AdaPaxelsItemGroup.ADAPAXELS_GROUP).register(content -> {
            for (Item item : items) {
                content.accept(item);
            }
        });
    }

    public static boolean isModLoaded(String id) {
        return FabricLoader.getInstance().isDevelopmentEnvironment() || FabricLoader.getInstance().isModLoaded(id);
    }

    public static Item.Properties paxel(Item.Properties properties, ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline) {
        return material.applyToolProperties(properties, APBlockTags.MINEABLE_WITH_PAXEL, attackDamageBaseline, attackSpeedBaseline, 0.0F);
    }

    public static Item.Properties paxel(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline) {
        return paxel(new Item.Properties(), material, attackDamageBaseline, attackSpeedBaseline);
    }

    public static Item register(ResourceKey<Item> id, Item.Properties properties) {
        return register(id, PaxelItem::new, properties);
    }

    public static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> factory, Item.Properties settings) {
        Item item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(settings.setId(key)));
        items.add(item);
        return item;
    }
}
