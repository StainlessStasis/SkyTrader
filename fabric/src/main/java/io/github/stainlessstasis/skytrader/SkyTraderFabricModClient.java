package io.github.stainlessstasis.skytrader;

import io.github.stainlessstasis.skytrader.client.SkyTraderRenderer;
import io.github.stainlessstasis.skytrader.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.HappyGhastRenderer;
import net.minecraft.client.renderer.entity.WanderingTraderRenderer;

public class SkyTraderFabricModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.SKY_TRADER, SkyTraderRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.SKY_TRADER_GHAST, HappyGhastRenderer::new);
    }
}
