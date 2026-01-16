package net.thevaliantsquidward.barlsmenagerie.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.thevaliantsquidward.barlsmenagerie.BarlsMenagerie;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.DartFrog;

import net.thevaliantsquidward.barlsmenagerie.reg.BMModelLayers;

public class DartFrogRenderer extends MobRenderer<DartFrog, DartFrogModel<DartFrog>> {

    public DartFrogRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new DartFrogModel<>(pContext.bakeLayer(BMModelLayers.DART_FROG_LAYER)), 0.2f);
    }

    private static final ResourceLocation STRAWBERRY = new ResourceLocation(BarlsMenagerie.MOD_ID, "textures/entity/dart_frog_strawberry.png");
    private static final ResourceLocation AZURE = new ResourceLocation(BarlsMenagerie.MOD_ID, "textures/entity/dart_frog_azure.png");
    private static final ResourceLocation GOLD = new ResourceLocation(BarlsMenagerie.MOD_ID, "textures/entity/dart_frog_golden.png");
    private static final ResourceLocation TOXIC = new ResourceLocation(BarlsMenagerie.MOD_ID, "textures/entity/dart_frog_toxic_mouth.png");

    @Override
    public ResourceLocation getTextureLocation(DartFrog butter) {
        return switch (butter.getVariant()) {
            case 1 -> GOLD;
            case 2 -> AZURE;
            case 3 -> TOXIC;

            default -> STRAWBERRY;
        };
    }

    @Override
    public void render(DartFrog pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}