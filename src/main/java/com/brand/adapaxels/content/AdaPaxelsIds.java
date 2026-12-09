package com.brand.adapaxels.content;

import com.brand.adapaxels.AdaPaxels;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class AdaPaxelsIds {

    public static final ResourceKey<Item> STACKED_NETHERITE = create("stacked_netherite");

    public static final ResourceKey<Item> WOODEN_PAXEL = createPaxel("wooden");
    public static final ResourceKey<Item> STONE_PAXEL = createPaxel("stone");
    public static final ResourceKey<Item> COPPER_PAXEL = createPaxel("copper");
    public static final ResourceKey<Item> IRON_PAXEL = createPaxel("iron");
    public static final ResourceKey<Item> GOLDEN_PAXEL = createPaxel("golden");
    public static final ResourceKey<Item> DIAMOND_PAXEL = createPaxel("diamond");
    public static final ResourceKey<Item> NETHERITE_PAXEL = createPaxel("netherite");

    public static final ResourceKey<Item> VIBRANIUM_PAXEL = createPaxel("vibranium");
    public static final ResourceKey<Item> ADAMANTIUM_PAXEL = createPaxel("adamantium");
    public static final ResourceKey<Item> NETHER_PAXEL = createPaxel("nether");
    public static final ResourceKey<Item> BRONZE_PAXEL = createPaxel("bronze");
    public static final ResourceKey<Item> RUBY_PAXEL = createPaxel("ruby");
    public static final ResourceKey<Item> SAPPHIRE_PAXEL = createPaxel("sapphire");
    public static final ResourceKey<Item> PERIDOT_PAXEL = createPaxel("peridot");
    public static final ResourceKey<Item> ENDERITE_PAXEL = createPaxel("enderite");
    public static final ResourceKey<Item> DRAGON_PAXEL = createPaxel("dragon");
    public static final ResourceKey<Item> ROSE_GOLD_PAXEL = createPaxel("rose_gold");

    public static ResourceKey<Item> create(final String name) {
        return ResourceKey.create(Registries.ITEM, AdaPaxels.id(name));
    }

    public static ResourceKey<Item> createPaxel(final String material) {
        return create(material + "_paxel");
    }
}
