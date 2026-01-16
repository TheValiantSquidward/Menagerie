package net.thevaliantsquidward.barlsmenagerie.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.thevaliantsquidward.barlsmenagerie.BarlsMenagerie;
import net.thevaliantsquidward.barlsmenagerie.entity.custom.Colugo;
import net.thevaliantsquidward.barlsmenagerie.reg.BMModelLayers;

public class ColugoRenderer extends MobRenderer<Colugo, ColugoModel<Colugo>> {

    public ColugoRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ColugoModel<>(pContext.bakeLayer(BMModelLayers.COLUGO_LAYER)), 0.2f);
    }

    private static final ResourceLocation COLUGO = new ResourceLocation(BarlsMenagerie.MOD_ID, "textures/entity/colugo.png");

    @Override
    public ResourceLocation getTextureLocation(Colugo butter) {
        return COLUGO;
    }

    @Override
    public void render(Colugo pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}