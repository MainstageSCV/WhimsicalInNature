package net.mainstage.whimsicalinnature.block;

import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.block.custom.PaxxanPlushBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.datafix.fixes.AbstractBlockPropertyFix;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.AmethystBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class WhimsicalBlocks {
    public static final Block PAXXAN_PLUSH = registerBlock("paxxan_plush", properties -> new PaxxanPlushBlock(properties.strength(0.5f)
            .sound(SoundType.WOOL)));

    public static final Block ABERRANT_BRICKS = registerBlock("aberrant_bricks",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));

    public static final Block RAW_ABERRANT = registerBlock("raw_aberrant",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));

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
