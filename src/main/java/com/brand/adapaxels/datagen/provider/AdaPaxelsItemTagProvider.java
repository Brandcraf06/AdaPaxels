package com.brand.adapaxels.datagen.provider;

import com.brand.adapaxels.content.AdaPaxelsIds;
import com.brand.adapaxels.tags.APItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;

import java.util.concurrent.CompletableFuture;

public class AdaPaxelsItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public AdaPaxelsItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, BlockTagsProvider blockTagProvider) {
        super(output, registriesFuture, blockTagProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        this.builder(APItemTags.PAXELS)
                .add(AdaPaxelsIds.WOODEN_PAXEL)
                .add(AdaPaxelsIds.STONE_PAXEL)
                .add(AdaPaxelsIds.COPPER_PAXEL)
                .add(AdaPaxelsIds.IRON_PAXEL)
                .add(AdaPaxelsIds.GOLDEN_PAXEL)
                .add(AdaPaxelsIds.DIAMOND_PAXEL)
                .add(AdaPaxelsIds.NETHERITE_PAXEL)

                .addOptional(AdaPaxelsIds.VIBRANIUM_PAXEL)
                .addOptional(AdaPaxelsIds.ADAMANTIUM_PAXEL)
                .addOptional(AdaPaxelsIds.NETHER_PAXEL)

                .addOptional(AdaPaxelsIds.BRONZE_PAXEL)
                .addOptional(AdaPaxelsIds.RUBY_PAXEL)
                .addOptional(AdaPaxelsIds.SAPPHIRE_PAXEL)
                .addOptional(AdaPaxelsIds.PERIDOT_PAXEL)
                .addOptional(AdaPaxelsIds.ENDERITE_PAXEL)
                .addOptional(AdaPaxelsIds.DRAGON_PAXEL)
                .addOptional(AdaPaxelsIds.ROSE_GOLD_PAXEL);

        this.builder(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("dragonloot", "explosion_resistant")))
                .addOptional(AdaPaxelsIds.DRAGON_PAXEL);

        this.builder(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("enderitemod", "enderite_tools")))
                .addOptional(AdaPaxelsIds.ENDERITE_PAXEL);

        this.builder(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("enderitemod", "enderite_items")))
                .addOptional(AdaPaxelsIds.ENDERITE_PAXEL);

        this.builder(ItemTags.AXES)
                .addTag(APItemTags.PAXELS);

        this.builder(ItemTags.PICKAXES)
                .addTag(APItemTags.PAXELS);

        this.builder(ItemTags.SHOVELS)
                .addTag(APItemTags.PAXELS);

        this.builder(ItemTags.HOES)
                .addTag(APItemTags.PAXELS);

        this.builder(ItemTags.CLUSTER_MAX_HARVESTABLES)
                .addTag(APItemTags.PAXELS);

        this.builder(ItemTags.PIGLIN_LOVED)
                .add(AdaPaxelsIds.GOLDEN_PAXEL);

        this.builder(APItemTags.NETHER_BRICK_TOOL_MATERIALS)
                .add(ItemIds.NETHER_BRICK);
    }
}
