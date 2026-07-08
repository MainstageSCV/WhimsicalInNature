package net.mainstage.whimsicalinnature.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.item.WhimsicalItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.level.block.Blocks;

public class WhimsicalModelProvider extends FabricModelProvider {
    public WhimsicalModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialBlock(WhimsicalBlocks.INFECTED_LOG, TexturedModel.COLUMN);
        blockStateModelGenerator.createTrivialBlock(WhimsicalBlocks.INFECTED_LEAVES, TexturedModel.LEAVES);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(WhimsicalItems.GLIMMERING_FLINT, ModelTemplates.FLAT_ITEM);

    }


    @Override
    public String getName() {
        return "WhimsicalModelProvider";
    }
}
