package me.dinnerbeef.compressium.generators;

import me.dinnerbeef.compressium.Compressium;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class CompressiumLootTableProvider extends BlockLootSubProvider {

    public CompressiumLootTableProvider(LootTableSubProvider.Context context) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {
        Compressium.REGISTERED_BLOCKS.forEach((k, v) -> v.forEach(e -> this.dropSelf(e.get())));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        List<Block> blocks = new ArrayList<>();
        Compressium.REGISTERED_BLOCKS.forEach((k, v) -> v.forEach(e -> blocks.add(e.get())));
        return blocks;
    }
}
