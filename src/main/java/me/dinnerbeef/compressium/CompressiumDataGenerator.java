package me.dinnerbeef.compressium;

import me.dinnerbeef.compressium.generators.*;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

public class CompressiumDataGenerator {

    @SubscribeEvent
    public static void dataRegistries(GatherDataRegistryEntriesEvent event) {
        event.recipe(CompressiumRecipeProvider::new)
                .lootTable(new LootTableProvider.SubProviderEntry(CompressiumLootTableProvider::new, LootContextParamSets.BLOCK));
    }

    @SubscribeEvent
    public static void dataClient(GatherDataEvent.Client event) {
        event.addProvider(output -> new CompressiumLanguageProvider(output, "en_us"));
        event.addProvider(CompressiumModelDataProvider::new);
        event.addProvider(CompressiumBlockTagProvider::new);
    }
}
