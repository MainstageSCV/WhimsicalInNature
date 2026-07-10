package net.mainstage.whimsicalinnature;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.registry.FuelValueEvents;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.entity.index.WhimsicalEntities;
import net.mainstage.whimsicalinnature.features.WhimsicalWorldPlacedFeatures;
import net.mainstage.whimsicalinnature.item.WhimsicalItems;
import net.mainstage.whimsicalinnature.particle.WhimsicalParticles;
import net.mainstage.whimsicalinnature.sound.WhimsicalSounds;
import net.mainstage.whimsicalinnature.worldgen.WhimsicalTreeDecoratorType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WhimsicalInNature implements ModInitializer {
	public static final String MOD_ID = "whimsicalinnature";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		WhimsicalItems.registerModItems();
		WhimsicalBlocks.registerModBlocks();
		WhimsicalSounds.registerModSounds();
		WhimsicalParticles.registerModParticles();
		WhimsicalTreeDecoratorType.registerTreeDecoratorTypes();

		WhimsicalEntities.registerModEntityTypes();
		WhimsicalEntities.registerAttributes();

		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, WhimsicalItems.WHIMSICAL_CREATIVE_TAB_KEY, WhimsicalItems.WHIMSICAL_CREATIVE_TAB);
		FuelValueEvents.BUILD.register((builder, context) -> {
		});

		BiomeModifications.addFeature(
				BiomeSelectors.tag(BiomeTags.HAS_ANCIENT_CITY),
				GenerationStep.Decoration.VEGETAL_DECORATION,
				WhimsicalWorldPlacedFeatures.INFECTED_TREE_PLACED_KEY
		);

	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
