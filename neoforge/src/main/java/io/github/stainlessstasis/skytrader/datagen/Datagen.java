package io.github.stainlessstasis.skytrader.datagen;

import io.github.stainlessstasis.skytrader.ModConstants;
import io.github.stainlessstasis.skytrader.trader.SkyTraderTrades;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.List;

@EventBusSubscriber
public class Datagen {
    @SubscribeEvent
    static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.VILLAGER_TRADE, SkyTraderTrades::bootstrapTrades)
                .add(Registries.TRADE_SET, SkyTraderTrades::bootstrapTradeSets)
                .add(Registries.ADVANCEMENT, new AdvancementProvider(List.of(SkyTraderAdvancementsGenerator::new)));
    }

    @SubscribeEvent
    static void gatherData(GatherDataEvent.Client event) {
        var lookupProvider = event.getWorldLookupProvider();
        event.createProvider(output -> new ModEntityTagProvider(output, lookupProvider, ModConstants.MOD_ID));
    }
}