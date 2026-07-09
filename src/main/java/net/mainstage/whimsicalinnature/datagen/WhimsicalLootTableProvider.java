package net.mainstage.whimsicalinnature.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class WhimsicalLootTableProvider extends FabricBlockLootSubProvider {
    protected WhimsicalLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(WhimsicalBlocks.INFECTED_BLOSSOM);
    }
}
