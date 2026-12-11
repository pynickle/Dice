package com.euphony.dice.fabric.client;

import com.euphony.dice.DiceClient;
import com.euphony.dice.entity.D6Model;
import com.euphony.dice.entity.DiceEntity;
import com.euphony.dice.entity.DiceEntityRenderer;
import com.euphony.dice.registries.DiceConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;

public final class DiceFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // 26.4: entity renderers live in the client registry system; the
        // registration key must match the entity type id (dice:dice_entity).
        EntityRendererProvider<DiceEntity> provider = DiceEntityRenderer::new;
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, DiceConstants.DICE_ENTITY_IDENTIFIER, provider);
        ModelLayerRegistry.registerModelLayer(D6Model.LAYER_LOCATION, D6Model::createBodyLayer);
        DiceClient.init();
    }
}
