package net.mainstage.whimsicalinnature.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.datagen.WhimsicalPaintings;
import net.mainstage.whimsicalinnature.item.custom.GlimmeringFlintItem;
import net.mainstage.whimsicalinnature.item.custom.MagicaeItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class WhimsicalItems {

    public static final Item MAGICAE = registerItem("magicae_book",
            MagicaeItem::new, new Item.Properties().stacksTo(1));

    public static final Item GLIMMERING_FLINT = registerItem("glimmering_flint",
            GlimmeringFlintItem::new, new Item.Properties().stacksTo(1).durability(64));

    public static final Item ASTRAL_ABERRANT = registerItem("astral_aberrant",
            Item::new, new Item.Properties());

    public static final Item ABERRANT_CHUNK = registerItem("aberrant_chunk",
            Item::new, new Item.Properties());

    public static final ResourceKey<CreativeModeTab> WHIMSICAL_CREATIVE_TAB_KEY = ResourceKey.create(
       BuiltInRegistries.CREATIVE_MODE_TAB.key(), WhimsicalInNature.id("creative_tab")
    );

    public static final CreativeModeTab WHIMSICAL_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(WhimsicalItems.MAGICAE))
            .title(Component.translatable("creativeTab.whimsicalinnature"))
            .displayItems((parameters, output) -> {
                output.accept(WhimsicalItems.MAGICAE);
                output.accept(WhimsicalItems.GLIMMERING_FLINT);
                output.accept(WhimsicalItems.ABERRANT_CHUNK);
                output.accept(WhimsicalItems.ASTRAL_ABERRANT);

                output.accept(WhimsicalBlocks.RAW_ABERRANT);
                output.accept(WhimsicalBlocks.ABERRANT_BRICKS);

                output.accept(WhimsicalBlocks.INFECTED_SAPLING);
                output.accept(WhimsicalBlocks.INFECTED_LOG);
                output.accept(WhimsicalBlocks.INFECTED_LEAVES);
                output.accept(WhimsicalBlocks.INFECTED_VINES);
                output.accept(WhimsicalBlocks.INFECTED_BLOSSOM);

                output.accept(WhimsicalBlocks.PAXXAN_PLUSH);
                output.accept(WhimsicalBlocks.MAINSTAGE_PLUSH);
            }).build();


    private static Item registerItem(String name, Function<Item.Properties, Item> function, Item.Properties properties) {
        return Registry.register(BuiltInRegistries.ITEM, WhimsicalInNature.id(name),
                function.apply(properties.setId(ResourceKey.create(Registries.ITEM, WhimsicalInNature.id(name)))));
    }

    public static void registerModItems() {
        WhimsicalInNature.LOGGER.info("Registering Items for " + WhimsicalInNature.MOD_ID);
    }
}
