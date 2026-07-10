package net.mainstage.whimsicalinnature.entity.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.entity.client.model.TheSpongeModel;
import net.mainstage.whimsicalinnature.entity.custom.TheSpongeEntity;
import net.mainstage.whimsicalinnature.entity.index.WhimsicalEntityModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class TheSpongeEntityRenderer extends LivingEntityRenderer<TheSpongeEntity, LivingEntityRenderState, TheSpongeModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(WhimsicalInNature.MOD_ID, "textures/entity/the_sponge.png");

    public TheSpongeEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new TheSpongeModel(context.bakeLayer(WhimsicalEntityModelLayers.THE_SPONGE)), 0.25f);
    }

    @Override
    public void submit(LivingEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YN.rotationDegrees(state.bodyRot));
        super.submit(state, poseStack, submitNodeCollector, camera);
        poseStack.popPose();
    }

    @Override
    public void extractRenderState(TheSpongeEntity entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.bodyRot = Mth.rotLerp(partialTicks, entity.yBodyRotO, entity.yBodyRot);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    protected boolean shouldShowName(TheSpongeEntity entity, double distanceToCameraSq) {
        return false;
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
