package net.mainstage.whimsicalinnature.datagen;

import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;

import java.util.Optional;

public class WhimsicalPaintings {
    public static final ResourceKey<PaintingVariant> MAINSTAGE_BABY = create("mainstage_baby");

    public static void bootstrap(BootstrapContext<PaintingVariant> context) {
        register(context, MAINSTAGE_BABY, 2, 2, true);
    }
    private static ResourceKey<PaintingVariant> create(final String id) {
        return ResourceKey.create(Registries.PAINTING_VARIANT, WhimsicalInNature.id(id));
    }

    private static void register(final BootstrapContext<PaintingVariant> context, final ResourceKey<PaintingVariant> key, final int width,
                                 final int height, final boolean hasAuthor)
    {
        context.register(key, new PaintingVariant(width, height, key.identifier(),
                Optional.of(Component.translatable(key.identifier().toLanguageKey("painting", "title")).withStyle(ChatFormatting.YELLOW)),
                hasAuthor ? Optional.of((Component.translatable(key.identifier().toLanguageKey("painting", "author")).withStyle(ChatFormatting.GRAY))) : Optional.empty()));
    }
}
