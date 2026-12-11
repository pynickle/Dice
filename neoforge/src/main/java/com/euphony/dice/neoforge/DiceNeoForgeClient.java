package com.euphony.dice.neoforge;

import com.euphony.dice.Dice;
import com.euphony.dice.entity.D6Model;
import com.euphony.dice.entity.DiceEntityRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@EventBusSubscriber(modid = Dice.MOD_ID, value = Dist.CLIENT)
public final class DiceNeoForgeClient {
    // 26.4: RegisterRenderers event was removed. Entity renderers are now
    // registered into BuiltInClientRegistries.ENTITY_RENDERER through a
    // DependentDeferredRegister, which writes before the registry freezes.
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(Dice.MOD_ID);

    private DiceNeoForgeClient() {
    }

    public static void registerEntityRenderer(IEventBus modBus) {
        ENTITY_RENDERERS.registerRenderer(DiceNeoForgeRegistries.DICE_ENTITY, DiceEntityRenderer::new);
        ENTITY_RENDERERS.register(modBus);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(D6Model.LAYER_LOCATION, D6Model::createBodyLayer);
    }
}
