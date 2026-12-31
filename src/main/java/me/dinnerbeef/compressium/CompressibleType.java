package me.dinnerbeef.compressium;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public enum CompressibleType {
    BLOCK("block", props -> new Block(props.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE))),
    METAL("block", props -> new Block(props.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.METAL))),
    NETHER_METAL("block", props -> new Block(props.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.NETHERITE_BLOCK))),
    DIRT("block", props -> new Block(props.strength(1.5f).sound(BlockSoundSets.GRAVEL))),
    CLAY("block", props -> new Block(props.strength(1.5f).sound(BlockSoundSets.GRAVEL))),
    COPPER("block", props -> new Block(props.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.COPPER))),
    SAND("falling", props -> new FallingDamageBlock(props.strength(1.5f).sound(BlockSoundSets.SAND))),
    GRAVEL("falling", props -> new FallingDamageBlock(props.strength(1.5f).sound(BlockSoundSets.GRAVEL))),
    NETHER_RACK("nether_rack", props -> new NetherrackBlock(props.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.NETHERRACK))),
    SOUL_SAND("soul_sand", props -> new SoulSandBlock(props.strength(1.5f).sound(BlockSoundSets.SOUL_SAND))),
    POWERED("powered", props -> new PoweredBlock(props.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.METAL)));

    private final String blockType;
    private final Function<BlockBehaviour.Properties, Block> constructor;

    CompressibleType(String block, Function<BlockBehaviour.Properties, Block> constructor) {
        this.blockType = block;
        this.constructor = constructor;
    }

    public String getBlockType() {
        return blockType;
    }

    public Function<BlockBehaviour.Properties, Block> getConstructor() {
        return constructor;
    }

}
