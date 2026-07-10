package net.mainstage.whimsicalinnature.entity.client.renderer.renderlayer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.entity.client.model.MainHorns;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.Identifier;

public class HornRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {


    public HornRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> renderer) {
        super(renderer);
    }


    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        if (state.nameTag != null && state.nameTag.getString().equals("MainstageSCV")) {
            poseStack.pushPose();

            poseStack.translate(0, -1.75, 0);


            poseStack.mulPose(Axis.YP.rotationDegrees(yRot));
            poseStack.rotateAround(Axis.XP.rotationDegrees(xRot), 0, 1.725f, 0);

            poseStack.translate(0, 0, 0);

            submitNodeCollector.submitModelPart(MainHorns.createBodyLayer().bakeRoot(), poseStack, RenderTypes.entityCutout(Identifier.fromNamespaceAndPath(WhimsicalInNature.MOD_ID, "textures/entity/horns.png")), lightCoords, OverlayTexture.NO_OVERLAY, null);

            poseStack.popPose();
        }
    }
}
