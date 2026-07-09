package net.mainstage.whimsicalinnature.features;

import com.mojang.serialization.MapCodec;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.worldgen.InfectedBlossomDecorator;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.BendingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WhimsicalWorldConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> INFECTED_TREE_CONFIGURED_KEY =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    WhimsicalInNature.id("infected_tree")
            );

    public static void configure(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        TreeConfiguration infectedTree = new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(WhimsicalBlocks.INFECTED_LOG),
                new CherryTrunkPlacer(4, 1, 1, UniformInt.of(2, 3), UniformInt.of(2, 4), UniformInt.of(-2, 0), ConstantInt.of(1)),
                BlockStateProvider.simple(WhimsicalBlocks.INFECTED_LEAVES),
                new CherryFoliagePlacer(UniformInt.of(4, 5), ConstantInt.of( 2), UniformInt.of(5, 6), 0.15f, 0.05f, 0.9f, 0.75f),
                new TwoLayersFeatureSize(0, 0, 0)
        ).decorators(Collections.singletonList(new InfectedBlossomDecorator(0.1f, 1, 1, 1, new ArrayList<Direction>(Direction.allShuffled(RandomSource.create()))))).build();
        context.register(INFECTED_TREE_CONFIGURED_KEY, new ConfiguredFeature<>(Feature.TREE, infectedTree));
    }
}
