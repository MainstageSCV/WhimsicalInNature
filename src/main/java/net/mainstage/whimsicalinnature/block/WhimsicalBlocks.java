package net.mainstage.whimsicalinnature.block;

import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.block.custom.*;
import net.mainstage.whimsicalinnature.features.InfectedSaplingGenerator;
import net.mainstage.whimsicalinnature.particle.WhimsicalParticles;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.datafix.fixes.AbstractBlockPropertyFix;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockCollisions;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

import static net.minecraft.world.level.block.Blocks.leavesProperties;

public class WhimsicalBlocks {
    public static final Block PAXXAN_PLUSH = registerBlock("paxxan_plush", properties -> new PaxxanPlushBlock(properties.strength(0.5f)
            .sound(SoundType.WOOL)));

    public static final Block MAINSTAGE_PLUSH = registerBlock("main_plush", properties -> new MainstagePlushBlock(properties.strength(0.5f)
            .sound(SoundType.WOOL)));

    public static final Block ABERRANT_BRICKS = registerBlock("aberrant_bricks",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));

    public static final Block RAW_ABERRANT = registerBlock("raw_aberrant",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));

    public static final Block INFECTED_LOG = registerBlock("infected_log",
            properties -> new RotatedPillarBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_WOOD)));

    public static final Block INFECTED_LEAVES = registerBlock("infected_leaves",
            properties -> new UntintedParticleLeavesBlock(0.02F, WhimsicalParticles.INFECTED_LEAVES, properties.mapColor(MapColor.COLOR_BLUE).sound(SoundType.LEAF_LITTER).strength(0.2f).randomTicks().noOcclusion().isSuffocating(Blocks::never).isViewBlocking(Blocks::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));

    public static final Block SPECTRAL_FIRE = registerBlock("spectral_fire",
            properties -> new SpectralFireBlock(properties.replaceable().noCollision().instabreak().lightLevel((statex) -> 15).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY), 10f));

    public static final Block INFECTED_VINES = registerBlock("infected_vines",
            properties -> new InfectedVinesBlock(properties.randomTicks().noCollision().randomTicks().instabreak().sound(SoundType.WEEPING_VINES).pushReaction(PushReaction.DESTROY)));

    public static final Block INFECTED_VINES_PLANT = registerBlock("infected_vines_plant",
            properties -> new InfectedVinesPlantBlock(properties.randomTicks().noCollision().randomTicks().instabreak().sound(SoundType.WEEPING_VINES).pushReaction(PushReaction.DESTROY)));

    public static final Block INFECTED_BLOSSOM = registerBlock("infected_blossom",
            properties -> new InfectedBlossomBlock(properties.mapColor(MapColor.COLOR_CYAN).instabreak().noCollision().lightLevel((statex) -> 2).sound(SoundType.SPORE_BLOSSOM).pushReaction(PushReaction.DESTROY)));

    public static final Block INFECTED_SAPLING = registerBlock("infected_sapling",
            properties -> new SaplingBlock(InfectedSaplingGenerator.INFECTED, properties.noCollision().randomTicks().instabreak().pushReaction(PushReaction.DESTROY).sound(SoundType.CHERRY_SAPLING)));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, WhimsicalInNature.id(name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, WhimsicalInNature.id(name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, WhimsicalInNature.id(name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, WhimsicalInNature.id(name)))));
    }

    public static void registerModBlocks() {
        WhimsicalInNature.LOGGER.info("Registering Blocks for " + WhimsicalInNature.MOD_ID);
    }
}
