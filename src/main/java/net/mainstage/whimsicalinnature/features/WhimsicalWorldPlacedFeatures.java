package net.mainstage.whimsicalinnature.features;

import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class WhimsicalWorldPlacedFeatures {
    public static final ResourceKey<PlacedFeature> INFECTED_TREE_PLACED_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    WhimsicalInNature.id("infected_tree_placed")
            );
    public static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        List<PlacementModifier> infectedTreeModifiers = List.of(
                RarityFilter.onAverageOnceEvery(5),
                InSquarePlacement.spread(),
                BiomeFilter.biome()
        );
        context.register(
                INFECTED_TREE_PLACED_KEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(WhimsicalWorldConfiguredFeatures.INFECTED_TREE_CONFIGURED_KEY),
                        infectedTreeModifiers
                )
        );
    }
}
