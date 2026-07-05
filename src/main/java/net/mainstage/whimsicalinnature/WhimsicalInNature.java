package net.mainstage.whimsicalinnature;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.item.WhimsicalItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WhimsicalInNature implements ModInitializer {
	public static final String MOD_ID = "whimsicalinnature";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		WhimsicalItems.registerModItems();
		WhimsicalBlocks.registerModBlocks();
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, WhimsicalItems.WHIMSICAL_CREATIVE_TAB_KEY, WhimsicalItems.WHIMSICAL_CREATIVE_TAB);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
