package net.mainstage.whimsicalinnature.entity.index;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.entity.custom.TheSpongeEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class WhimsicalEntities {

    public static final EntityType<TheSpongeEntity> THE_SPONGE = registerVanilla(
            "the_sponge",
            EntityType.Builder.<TheSpongeEntity>of(TheSpongeEntity::new, MobCategory.MISC)
                    .sized(1.25f, 1.75f)
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(WhimsicalInNature.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    private static <T extends Entity> EntityType<T> registerVanilla(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.withDefaultNamespace(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerModEntityTypes() {
    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(THE_SPONGE, TheSpongeEntity.createAttributes());
    }
}
