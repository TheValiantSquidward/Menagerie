package net.thevaliantsquidward.barlsmenagerie.entity.client;// Made with Blockbench 4.12.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class ColugoModel<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "barl_colugo"), "main");
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart left_limb;
	private final ModelPart left_arm;
	private final ModelPart left_leg;
	private final ModelPart right_limb;
	private final ModelPart right_arm;
	private final ModelPart right_leg;

	public ColugoModel(ModelPart root) {
		this.root = root.getChild("root");
		this.head = this.root.getChild("head");
		this.body = this.root.getChild("body");
		this.tail = this.body.getChild("tail");
		this.left_limb = this.body.getChild("left_limb");
		this.left_arm = this.left_limb.getChild("left_arm");
		this.left_leg = this.left_limb.getChild("left_leg");
		this.right_limb = this.body.getChild("right_limb");
		this.right_arm = this.right_limb.getChild("right_arm");
		this.right_leg = this.right_limb.getChild("right_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 22.0F, 0.0F));

		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(36, 35).addBox(-2.5F, -2.0F, -6.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(31, 26).addBox(1.5F, -2.0F, -6.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.002F))
		.texOffs(31, 26).mirror().addBox(-3.5F, -2.0F, -6.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.002F)).mirror(false)
		.texOffs(1, 39).addBox(-1.0F, 1.0F, -8.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(2, 2).addBox(1.5F, -3.0F, -2.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(2, 2).mirror().addBox(-3.5F, -3.0F, -2.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -1.0F, -2.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(4, 27).addBox(-3.0F, -1.0F, -1.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.002F)), PartPose.offset(0.0F, 0.0F, -2.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(52, 23).addBox(-3.0F, 0.5F, 0.0F, 6.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(34, 23).addBox(-3.0F, 0.49F, 0.0F, 6.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 7.0F));

		PartDefinition left_limb = body.addOrReplaceChild("left_limb", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, 1.0F, 3.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition left_arm = left_limb.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(68, 12).addBox(-1.0F, 0.5F, -8.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(15, 13).addBox(-1.0F, 0.49F, -8.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -2.0F));

		PartDefinition left_leg = left_limb.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(68, 2).addBox(-1.0F, 0.5F, -2.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(15, 3).addBox(-1.0F, 0.49F, -2.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 2.0F));

		PartDefinition right_limb = body.addOrReplaceChild("right_limb", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 1.0F, 3.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition right_arm = right_limb.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(68, 12).mirror().addBox(-7.0F, 0.5F, -8.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(15, 13).mirror().addBox(-7.0F, 0.49F, -8.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 0.0F, -2.0F));

		PartDefinition right_leg = right_limb.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(68, 2).mirror().addBox(-7.0F, 0.5F, -2.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(15, 3).mirror().addBox(-7.0F, 0.49F, -2.0F, 8.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 0.0F, 2.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}