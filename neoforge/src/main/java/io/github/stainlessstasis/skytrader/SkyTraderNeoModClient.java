package io.github.stainlessstasis.skytrader;

import io.github.stainlessstasis.skytrader.client.SkyTraderRenderer;
import net.minecraft.client.renderer.entity.HappyGhastRenderer;
import net.minecraft.client.renderer.entity.WanderingTraderRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = ModConstants.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber
public class SkyTraderNeoModClient {
    public SkyTraderNeoModClient(IEventBus modBus) {
        var renderers = DependentDeferredRegister.createEntityRenderers(ModConstants.MOD_ID);
        renderers.registerRenderer(SkyTraderNeoMod.TRADER_HOLDER, SkyTraderRenderer::new);
        renderers.registerRenderer(SkyTraderNeoMod.GHAST_HOLDER, HappyGhastRenderer::new);
        renderers.register(modBus);
    }
}
