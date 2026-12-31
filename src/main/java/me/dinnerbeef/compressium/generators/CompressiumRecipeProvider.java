package me.dinnerbeef.compressium.generators;

import com.mojang.logging.LogUtils;
import me.dinnerbeef.compressium.Compressium;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import org.slf4j.Logger;

public class CompressiumRecipeProvider extends RecipeProvider {

    private static final Logger LOGGER = LogUtils.getLogger();

    public CompressiumRecipeProvider(BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        super(recipes, advancements);
    }

    @Override
    protected void buildRecipes() {
        Compressium.REGISTERED_BLOCKS.forEach((k, v) -> {
            var name = k.name().toLowerCase();
            Block baseBlock = BuiltInRegistries.BLOCK.get(k.baseResourceLocation())
                    .map(Holder.Reference::value)
                    .orElse(null);
            if (baseBlock == null) {
                LOGGER.warn("Could not find base block for {}, skipping recipe generation.", name);
                return;
            }

            ShapelessRecipeBuilder
                    .shapeless(items, RecipeCategory.BUILDING_BLOCKS, baseBlock, 9)
                    .requires(v.get(0).get())
                    .unlockedBy("has_compressed_" + name + "_x1", has(v.get(0).get()))
                    .save(output, ResourceKey.create(Registries.RECIPE,
                            Identifier.parse(Compressium.MODID + ":" + name + "/uncraft/" + name + "_1")));

            ShapedRecipeBuilder
                    .shaped(items, RecipeCategory.BUILDING_BLOCKS, v.get(0).get())
                    .define('#', baseBlock)
                    .pattern("###").pattern("###").pattern("###")
                    .unlockedBy("has_" + name, has(baseBlock))
                    .save(output, ResourceKey.create(Registries.RECIPE,
                            Identifier.parse(Compressium.MODID + ":" + name + "/compact/" + name + "_1")));

            for (int i = 0; i < v.size() - 1; i++) {
                int index = i + 1;
                ShapelessRecipeBuilder
                        .shapeless(items, RecipeCategory.BUILDING_BLOCKS, v.get(index - 1).get(), 9)
                        .requires(v.get(index).get())
                        .unlockedBy("has_compressed_" + name + "_x" + (index + 1), has(v.get(index).get()))
                        .save(output, ResourceKey.create(Registries.RECIPE,
                                Identifier.parse(Compressium.MODID + ":" + name + "/uncraft/" + name + "_" + (index + 1))));

                ShapedRecipeBuilder
                        .shaped(items, RecipeCategory.BUILDING_BLOCKS, v.get(index).get())
                        .define('#', v.get(index - 1).get())
                        .pattern("###").pattern("###").pattern("###")
                        .unlockedBy("has_compressed_" + name + "_x" + index, has(v.get(index - 1).get()))
                        .save(output, ResourceKey.create(Registries.RECIPE,
                                Identifier.parse(Compressium.MODID + ":" + name + "/compact/" + name + "_" + (index + 1))));
            }
        });
    }
}
