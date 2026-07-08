package net.mainstage.whimsicalinnature.particle;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class WhimsicalParticles {

    public static final SimpleParticleType CRYSTAL_SHATTER_PARTICLE = registerParticle("crystal_shatter");

    private static SimpleParticleType registerParticle(String name) {
        SimpleParticleType simpleParticleType = FabricParticleTypes.simple();
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, WhimsicalInNature.id(name), simpleParticleType);
    }

    public static void registerModParticles() {
        WhimsicalInNature.LOGGER.info("Registering particles for " + WhimsicalInNature.MOD_ID);
    }
}
