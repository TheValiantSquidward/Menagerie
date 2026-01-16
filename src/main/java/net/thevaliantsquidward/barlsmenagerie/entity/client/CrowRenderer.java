package net.thevaliantsquidward.barlsmenagerie.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.thevaliantsquidward.barlsmenagerie.BarlsMenagerie;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Crow;
import net.thevaliantsquidward.barlsmenagerie.reg.BMModelLayers;

public class CrowRenderer extends MobRenderer<Crow, CrowModel<Crow>> {

    public CrowRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new CrowModel<>(pContext.bakeLayer(BMModelLayers.CROW_LAYER)), 0.2f);
    }

    private static final ResourceLocation CROW = new ResourceLocation(BarlsMenagerie.MOD_ID, "textures/entity/crow.png");

    @Override
    public ResourceLocation getTextureLocation(Crow butter) {
        return CROW;
    }

    @Override
    public void render(Crow pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}