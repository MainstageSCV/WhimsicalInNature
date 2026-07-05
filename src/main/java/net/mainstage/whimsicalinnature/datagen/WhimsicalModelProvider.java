package net.mainstage.whimsicalinnature.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.item.WhimsicalItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class WhimsicalModelProvider extends FabricModelProvider {
    public WhimsicalModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialCube(WhimsicalBlocks.ABERRANT_BRICKS);
        blockStateModelGenerator.createTrivialCube(WhimsicalBlocks.RAW_ABERRANT);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(WhimsicalItems.ABERRANT_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(WhimsicalItems.ASTRAL_ABERRANT, ModelTemplates.FLAT_ITEM);

    }

    @Override
    public String getName() {
        return "WhimsicalModelProvider";
    }
}
