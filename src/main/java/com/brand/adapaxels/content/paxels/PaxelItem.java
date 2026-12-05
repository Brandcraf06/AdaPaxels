package com.brand.adapaxels.content.paxels;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.item.context.UseOnContext;

import java.util.List;

public class PaxelItem extends Item {
    private static final List<ResourceKey<BlockTransformer>> BLOCK_TRANSFORMERS = List.of(BlockTransformers.AXE, BlockTransformers.SHOVEL);

    public PaxelItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        HolderLookup.RegistryLookup<BlockTransformer> lookup = context.getLevel().registryAccess().lookupOrThrow(Registries.BLOCK_TRANSFORMER);

        for (ResourceKey<BlockTransformer> key : BLOCK_TRANSFORMERS) {
            InteractionResult result = lookup.getOrThrow(key).value().transformBlock(context);
            if (result != InteractionResult.PASS) {
                return result;
            }
        }
        return super.useOn(context);
    }
}