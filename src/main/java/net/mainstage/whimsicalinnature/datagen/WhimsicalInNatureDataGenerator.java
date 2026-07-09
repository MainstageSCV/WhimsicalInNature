package net.mainstage.whimsicalinnature.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator.Pack;
import net.mainstage.whimsicalinnature.features.WhimsicalWorldConfiguredFeatures;
import net.mainstage.whimsicalinnature.features.WhimsicalWorldPlacedFeatures;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class WhimsicalInNatureDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(WhimsicalModelProvider::new);
		pack.addProvider(WhimsicalRecipeProvider::new);
		pack.addProvider(WhimsicalWorldgenProvider::new);
		pack.addProvider(WhimsicalRegistryDataProvider::new);
		pack.addProvider(WhimsicalLootTableProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.CONFIGURED_FEATURE, WhimsicalWorldConfiguredFeatures::configure);
		registryBuilder.add(Registries.PLACED_FEATURE, WhimsicalWorldPlacedFeatures::configure);
		registryBuilder.add(Registries.PAINTING_VARIANT, WhimsicalPaintings::bootstrap);
	}
}
