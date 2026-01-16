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

public class ElephantModel<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "menagerie_elephant"), "main");
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart hair;
	private final ModelPart mouth;
	private final ModelPart left_tusk;
	private final ModelPart left_tusktip;
	private final ModelPart right_tusk;
	private final ModelPart right_tusktip;
	private final ModelPart left_ear;
	private final ModelPart right_ear;
	private final ModelPart trunkbase;
	private final ModelPart trunk;
	private final ModelPart trunktip;
	private final ModelPart body;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart left_leg;
	private final ModelPart right_leg;
	private final ModelPart tail;

	public ElephantModel(ModelPart root) {
		this.root = root.getChild("root");
		this.head = this.root.getChild("head");
		this.hair = this.head.getChild("hair");
		this.mouth = this.head.getChild("mouth");
		this.left_tusk = this.head.getChild("left_tusk");
		this.left_tusktip = this.left_tusk.getChild("left_tusktip");
		this.right_tusk = this.head.getChild("right_tusk");
		this.right_tusktip = this.right_tusk.getChild("right_tusktip");
		this.left_ear = this.head.getChild("left_ear");
		this.right_ear = this.head.getChild("right_ear");
		this.trunkbase = this.head.getChild("trunkbase");
		this.trunk = this.trunkbase.getChild("trunk");
		this.trunktip = this.trunk.getChild("trunktip");
		this.body = this.root.getChild("body");
		this.left_arm = this.body.getChild("left_arm");
		this.right_arm = this.body.getChild("right_arm");
		this.left_leg = this.body.getChild("left_leg");
		this.right_leg = this.body.getChild("right_leg");
		this.tail = this.body.getChild("tail");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 9.0F));

		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(92, 58).addBox(-10.0F, -10.0F, -15.0F, 20.0F, 20.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, -21.0F));

		PartDefinition hair = head.addOrReplaceChild("hair", CubeListBuilder.create().texOffs(6, 7).addBox(-4.5F, -10.0F, 5.0F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, -14.0F));

		PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(129, 39).addBox(-3.0F, 0.0F, -12.0F, 6.0F, 2.0F, 12.0F, new CubeDeformation(0.002F)), PartPose.offset(0.0F, 8.0F, -3.0F));

		PartDefinition left_tusk = head.addOrReplaceChild("left_tusk", CubeListBuilder.create().texOffs(44, 139).addBox(-6.0F, 0.0F, 0.0F, 4.0F, 16.0F, 6.0F, new CubeDeformation(0.01F)), PartPose.offset(12.0F, 8.0F, -15.0F));

		PartDefinition left_tusktip = left_tusk.addOrReplaceChild("left_tusktip", CubeListBuilder.create().texOffs(104, 38).addBox(-5.0F, 12.2322F, -15.8396F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -0.2322F, -0.1604F));

		PartDefinition right_tusk = head.addOrReplaceChild("right_tusk", CubeListBuilder.create().texOffs(44, 139).mirror().addBox(2.0F, 0.0F, 0.0F, 4.0F, 16.0F, 6.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(-12.0F, 8.0F, -15.0F));

		PartDefinition right_tusktip = right_tusk.addOrReplaceChild("right_tusktip", CubeListBuilder.create().texOffs(104, 38).mirror().addBox(1.0F, 12.2322F, -15.8396F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, -0.2322F, -0.1604F));

		PartDefinition left_ear = head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(44, 112).addBox(-1.0F, -10.0F, -1.0F, 16.0F, 26.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, -2.0F, -4.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition right_ear = head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(44, 112).mirror().addBox(-15.0F, -10.0F, -1.0F, 16.0F, 26.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-10.0F, -2.0F, -4.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition trunkbase = head.addOrReplaceChild("trunkbase", CubeListBuilder.create().texOffs(0, 112).addBox(-6.0F, -4.0F, -6.0F, 12.0F, 22.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -15.0F));

		PartDefinition trunk = trunkbase.addOrReplaceChild("trunk", CubeListBuilder.create().texOffs(78, 137).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 26.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 18.0F, -1.0F));

		PartDefinition trunktip = trunk.addOrReplaceChild("trunktip", CubeListBuilder.create().texOffs(116, 139).addBox(-3.0F, -2.0F, 0.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 58).addBox(-12.0F, -14.0F, -1.0F, 24.0F, 32.0F, 22.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-14.0F, -16.0F, 21.0F, 28.0F, 34.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -21.0F));

		PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(92, 94).addBox(-5.5F, -4.0F, -6.0F, 12.0F, 31.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(8.5F, 13.0F, 7.0F));

		PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(92, 94).mirror().addBox(-6.5F, -4.0F, -6.0F, 12.0F, 31.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-8.5F, 13.0F, 7.0F));

		PartDefinition left_leg = body.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(104, 0).addBox(-5.5F, -3.0F, -6.0F, 12.0F, 26.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(8.5F, 17.0F, 37.0F));

		PartDefinition right_leg = body.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(104, 0).mirror().addBox(-6.5F, -3.0F, -6.0F, 12.0F, 26.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-8.5F, 17.0F, 37.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(106, 137).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 38.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 46.0F));

		PartDefinition Tuff_r1 = tail.addOrReplaceChild("Tuff_r1", CubeListBuilder.create().texOffs(140, 94).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 36.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Tuff_r2 = tail.addOrReplaceChild("Tuff_r2", CubeListBuilder.create().texOffs(140, 94).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 36.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}