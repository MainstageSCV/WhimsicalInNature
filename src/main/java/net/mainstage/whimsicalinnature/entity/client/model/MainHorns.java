package net.mainstage.whimsicalinnature.entity.client.model;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class MainHorns extends EntityModel<AvatarRenderState> {
	private final ModelPart Horns;
	private final ModelPart rightEar;
	private final ModelPart leftEar;

	public MainHorns(ModelPart root) {
		super(root);
		this.Horns = root.getChild("Horns");
		this.rightEar = this.Horns.getChild("rightEar");
		this.leftEar = this.Horns.getChild("leftEar");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Horns = partdefinition.addOrReplaceChild("Horns", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 21.25F, -2.85F, -0.0873F, 0.0F, 0.0F));

		PartDefinition rightEar = Horns.addOrReplaceChild("rightEar", CubeListBuilder.create(), PartPose.offset(-3.5F, -23.25F, -1.25F));

		PartDefinition cube_r1 = rightEar.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 14).addBox(-1.0F, -2.0F, 0.0F, 1.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-1.0F, -2.0F, 0.0F, 1.0F, 3.0F, 11.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition leftEar = Horns.addOrReplaceChild("leftEar", CubeListBuilder.create(), PartPose.offset(3.5F, -23.25F, -1.25F));

		PartDefinition cube_r2 = leftEar.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 0).addBox(0.0F, -2.0F, 0.0F, 1.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).mirror().addBox(0.0F, -2.0F, 0.0F, 1.0F, 3.0F, 11.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.2182F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

}