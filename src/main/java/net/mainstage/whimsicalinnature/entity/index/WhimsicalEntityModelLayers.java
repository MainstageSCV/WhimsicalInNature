package net.mainstage.whimsicalinnature.entity.index;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.entity.client.model.TheSpongeModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class WhimsicalEntityModelLayers {
    public static final ModelLayerLocation THE_SPONGE = createMain("the_sponge");

    private static ModelLayerLocation createMain(String name) {
        return new ModelLayerLocation(Identifier.fromNamespaceAndPath(WhimsicalInNature.MOD_ID, name), "main");
    }

    public static void registerModelLayers() {
        ModelLayerRegistry.registerModelLayer(THE_SPONGE, TheSpongeModel::createBodyLayer);
    }
}
