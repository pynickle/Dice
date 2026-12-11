package com.euphony.dice.neoforge.datagen;

import com.euphony.dice.Dice;
import com.euphony.dice.neoforge.DiceNeoForgeRegistries;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

public class ModelGenerator extends ModelProvider {
    public ModelGenerator(PackOutput packOutput) {
        super(packOutput, Dice.MOD_ID);
    }

    protected void registerModels(@NotNull BlockModelGenerators blockModels, @NotNull ItemModelGenerators itemModels) {
        // 26.2: the item registry is already frozen during datagen, so constructing
        // throwaway Item instances fails in Item.<init> (createIntrusiveHolder).
        // Use the mod's registered items instead, like vanilla uses Items.*.
        DiceNeoForgeRegistries.DICE_ITEMS.forEach(item -> itemModel(itemModels, item.get()));
    }

    public void itemModel(ItemModelGenerators itemModels, Item item) {
        this.itemModel(itemModels, item, ModelTemplates.FLAT_ITEM);
    }

    public void itemModel(ItemModelGenerators itemModels, Item item, ModelTemplate template) {
        itemModels.generateFlatItem(item, template);
    }
}
