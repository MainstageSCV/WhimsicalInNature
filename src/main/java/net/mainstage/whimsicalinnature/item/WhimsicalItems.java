package net.mainstage.whimsicalinnature.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.item.custom.MagicaeItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class WhimsicalItems {

    public static final Item MAGICAE = registerItem("magicae_book",
            MagicaeItem::new);

    public static final Item ASTRAL_ABERRANT = registerItem("astral_aberrant",
            Item::new);

    public static final Item ABERRANT_CHUNK = registerItem("aberrant_chunk",
            Item::new);

    public static final ResourceKey<CreativeModeTab> WHIMSICAL_CREATIVE_TAB_KEY = ResourceKey.create(
       BuiltInRegistries.CREATIVE_MODE_TAB.key(), WhimsicalInNature.id("creative_tab")
    );

    public static final CreativeModeTab WHIMSICAL_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(WhimsicalItems.MAGICAE))
            .title(Component.translatable("creativeTab.whimsicalinnature"))
            .displayItems((parameters, output) -> {
                output.accept(WhimsicalItems.MAGICAE);
                output.accept(WhimsicalItems.ABERRANT_CHUNK);
                output.accept(WhimsicalItems.ASTRAL_ABERRANT);

                output.accept(WhimsicalBlocks.RAW_ABERRANT);
                output.accept(WhimsicalBlocks.ABERRANT_BRICKS);
            }).build();


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, WhimsicalInNature.id(name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, WhimsicalInNature.id(name)))));
    }

    public static void registerModItems() {
        WhimsicalInNature.LOGGER.info("Registering Items for " + WhimsicalInNature.MOD_ID);
    }
}
