package net.mainstage.whimsicalinnature.features;

import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class InfectedSaplingGenerator {
    public static final TreeGrower INFECTED = new TreeGrower(WhimsicalInNature.MOD_ID + ":infected",
            Optional.empty(), Optional.of(WhimsicalWorldConfiguredFeatures.INFECTED_TREE_CONFIGURED_KEY), Optional.empty());
}
