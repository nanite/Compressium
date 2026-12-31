package me.dinnerbeef.compressium;

import me.dinnerbeef.compressium.generators.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.concurrent.CompletableFuture;

public class CompressiumDataGenerator {

    @SubscribeEvent
    public static void dataRegistries(GatherDataRegistryEntriesEvent event) {
        event.recipe(CompressiumRecipeProvider::new)
                .lootTable(new LootTableProvider.SubProviderEntry(CompressiumLootTableProvider::new, LootContextParamSets.BLOCK));
    }

    @SubscribeEvent
    public static void dataClient(GatherDataEvent.Client event) {
        final DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getWorldLookupProvider();

        generator.addProvider(true, new CompressiumLanguageProvider(packOutput, "en_us"));
        generator.addProvider(true, new CompressiumModelDataProvider(packOutput));
        generator.addProvider(true, new CompressiumBlockTagProvider(packOutput, lookupProvider));
    }
}
