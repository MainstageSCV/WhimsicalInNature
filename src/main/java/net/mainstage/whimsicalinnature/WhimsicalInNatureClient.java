package net.mainstage.whimsicalinnature;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.particle.WhimsicalParticles;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.particle.PortalParticle;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WhimsicalInNatureClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		ParticleProviderRegistry.getInstance().register(WhimsicalParticles.CRYSTAL_SHATTER_PARTICLE, EndRodParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(WhimsicalParticles.INFECTED_LEAVES, FallingLeavesParticle.PaleOakProvider::new);

	}
}
